#include <iostream>
#include <fstream>
#include <vector>
#include <chrono>
#include <cstring>
#include <thread>
#include <atomic>

// ================== Barrera de giro ==================
class SpinBarrier {
public:
    explicit SpinBarrier(int n) : N(n), count(n), sense(0) {}

    void wait() {
        thread_local static int local_sense = 0;
        local_sense ^= 1;
        int my_sense = local_sense;
        if (count.fetch_sub(1, std::memory_order_acq_rel) == 1) {
            count.store(N, std::memory_order_relaxed);
            sense.store(my_sense, std::memory_order_release);
        } else {
            while (sense.load(std::memory_order_acquire) != my_sense) {
#if defined(__x86_64__) || defined(_M_X64) || defined(__i386__) || defined(_M_IX86)
                __builtin_ia32_pause();
#elif defined(__aarch64__) || defined(_M_ARM64)
                __asm__ volatile("yield" ::: "memory");
#else
                std::this_thread::yield();
#endif
            }
        }
    }

private:
    const int N;
    std::atomic<int> count;
    std::atomic<int> sense;
};

// ================== Conversiones IEEE-754 ==================
inline uint32_t float_to_key(float f) {
    uint32_t x;
    std::memcpy(&x, &f, sizeof(x));
    uint32_t mask = (uint32_t(-(int32_t(x >> 31))) | 0x80000000u);
    return x ^ mask;
}

inline float key_to_float(uint32_t k) {
    uint32_t mask = ((k >> 31) - 1) | 0x80000000u;
    uint32_t x = k ^ mask;
    float f;
    std::memcpy(&f, &x, sizeof(f));
    return f;
}

// ================== Prefix scan (llamado solo por tid==0) ==================
// histograms[t * RADIX + b] = conteo del hilo t en bucket b
// Salida: local_off[t * RADIX + b] = cursor de escritura del hilo t en bucket b
static void build_offsets(uint32_t* histograms, size_t* local_off,
                           size_t* bucket_start, unsigned P, int RADIX)
{
    // Paso 1: sumar totales por bucket y calcular prefix sum global
    size_t acum = 0;
    for (int b = 0; b < RADIX; ++b) {
        bucket_start[b] = acum;          // offset global de inicio del bucket b
        for (unsigned t = 0; t < P; ++t)
            acum += histograms[t * RADIX + b];
    }

    // Paso 2: repartir offsets a cada hilo
    // local_off[t][b] = bucket_start[b] + sum(histograms[0..t-1][b])
    for (int b = 0; b < RADIX; ++b) {
        size_t off = bucket_start[b];
        for (unsigned t = 0; t < P; ++t) {
            local_off[t * RADIX + b] = off;
            off += histograms[t * RADIX + b];
        }
    }
}

// ================== Radix Sort paralelo (2 pasadas de 16 bits) ==================
void parallel_radix_sort(std::vector<float>& arr) {
    const size_t n = arr.size();
    if (n <= 1) return;

    const unsigned P = std::max(1u, std::thread::hardware_concurrency());
    constexpr int RADIX = 65536;
    constexpr size_t ALIGN = 64;

    std::vector<uint32_t> buf1(n), buf2(n);

    auto aligned_alloc_vec = [&](size_t count_elems, auto* dummy) {
        using T = std::remove_pointer_t<decltype(dummy)>;
        size_t extra = ALIGN / sizeof(T);
        std::vector<T> raw(count_elems + extra);
        T* ptr = raw.data();
        while (reinterpret_cast<uintptr_t>(ptr) % ALIGN != 0) ++ptr;
        return std::make_pair(std::move(raw), ptr);
    };

    auto [hist_raw, histograms]   = aligned_alloc_vec(P * RADIX, (uint32_t*)nullptr);
    auto [lo_raw,   local_off]    = aligned_alloc_vec(P * RADIX, (size_t*)nullptr);
    auto [bs_raw,   bucket_start] = aligned_alloc_vec((size_t)RADIX, (size_t*)nullptr);

    SpinBarrier barrier(P);

    auto worker = [&](unsigned tid) {
        const size_t chunk = (n + P - 1) / P;
        const size_t start = tid * chunk;
        const size_t end   = std::min(start + chunk, n);

        uint32_t* local_hist = histograms + tid * RADIX;
        size_t*   my_off     = local_off  + tid * RADIX;

        // ===== Pasada 0: float → buf2, bits [0-15] =====
        {
            constexpr int      despl = 0;
            constexpr uint32_t mask  = RADIX - 1;

            std::memset(local_hist, 0, RADIX * sizeof(uint32_t));
            for (size_t i = start; i < end; ++i) {
                uint32_t c = float_to_key(arr[i]);
                buf1[i] = c;
                local_hist[(c >> despl) & mask]++;
            }
            barrier.wait();   // B0

            if (tid == 0)
                build_offsets(histograms, local_off, bucket_start, P, RADIX);
            barrier.wait();   // B1

            uint32_t*       dst = buf2.data();
            const uint32_t* src = buf1.data();
            constexpr size_t PF = 16;
            for (size_t i = start; i < end; ++i) {
                if (i + PF < end)
                    __builtin_prefetch(dst + my_off[(src[i+PF] >> despl) & mask], 1, 1);
                uint32_t c    = src[i];
                size_t   cubo = (c >> despl) & mask;
                dst[my_off[cubo]++] = c;
            }
            barrier.wait();   // B2
        }

        // ===== Pasada 1: buf2 → arr (float), bits [16-31] =====
        {
            constexpr int      despl = 16;
            constexpr uint32_t mask  = RADIX - 1;

            std::memset(local_hist, 0, RADIX * sizeof(uint32_t));
            const uint32_t* src = buf2.data();
            for (size_t i = start; i < end; ++i)
                local_hist[(src[i] >> despl) & mask]++;
            barrier.wait();   // B3

            if (tid == 0)
                build_offsets(histograms, local_off, bucket_start, P, RADIX);
            barrier.wait();   // B4

            float*          dst = arr.data();
            constexpr size_t PF = 16;
            for (size_t i = start; i < end; ++i) {
                if (i + PF < end)
                    __builtin_prefetch(dst + my_off[(src[i+PF] >> despl) & mask], 1, 1);
                uint32_t c    = src[i];
                size_t   cubo = (c >> despl) & mask;
                dst[my_off[cubo]++] = key_to_float(c);
            }
            barrier.wait();   // B5
        }
    };

    std::vector<std::jthread> threads;
    threads.reserve(P - 1);
    for (unsigned t = 1; t < P; ++t)
        threads.emplace_back(worker, t);
    worker(0);
}

// ================== Validación ==================
bool validate_sorted(const std::vector<float>& vec) {
    for (size_t i = 1; i < vec.size(); ++i)
        if (vec[i] < vec[i-1]) return false;
    return true;
}

int main(int argc, char* argv[]) {
    // Acepta ruta como argumento: ./programa /ruta/a/output.txt
    // Si no se pasa argumento, busca output.txt junto al ejecutable
    std::string path = "output.txt";
    if (argc >= 2) {
        path = argv[1];
    } else {
        // Intentar construir ruta relativa al ejecutable (resuelve el bug de Release en CLion)
        std::string exe(argv[0]);
        auto sep = exe.find_last_of("/\\");
        if (sep != std::string::npos)
            path = exe.substr(0, sep + 1) + "output.txt";
    }

    std::vector<float> numbers;
    std::ifstream in(path);
    if (!in) {
        std::cerr << "No se pudo abrir: " << path << "\n";
        std::cerr << "Uso: " << argv[0] << " [ruta/a/output.txt]\n";
        return 1;
    }
    float num;
    while (in >> num) numbers.push_back(num);
    in.close();

    std::cout << "Archivo: " << path << "\n";
    std::cout << "Vector (size): " << numbers.size() << "\n";

    auto t0 = std::chrono::high_resolution_clock::now();
    parallel_radix_sort(numbers);
    auto t1 = std::chrono::high_resolution_clock::now();

    std::cout << "Tiempo: "
              << std::chrono::duration_cast<std::chrono::milliseconds>(t1 - t0).count()
              << " mili.\n";
    std::cout << "Ordenado: " << (validate_sorted(numbers) ? "Sí" : "No") << "\n";

    std::cout << "Primeros 10: ";
    for (size_t i = 0; i < std::min(numbers.size(), size_t(10)); ++i)
        std::cout << numbers[i] << " ";
    std::cout << "\n";

    return 0;
}
