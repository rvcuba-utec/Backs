#include <cstddef>
#include <type_traits>
#include <vector>
#include <random>
#include <iostream>

template<typename T>
concept Arithmetic = std::is_same_v<T, int> || std::is_same_v<T, double> || std::is_same_v<T, float> || std::is_same_v<T, char>;

template <Arithmetic T>
class Range {
    T a, b;
    size_t n;
    std::vector<double> array;

    public:
    template<typename U>
    friend void print(const Range<U>& obj);

    Range(T start, T end, size_t number) : a(start), b(end), n(number) {
        array.resize(n);

        std::random_device rd;
        std::mt19937 gen(rd());
        std::uniform_real_distribution<double> unif(a, b);

        for (size_t i = 0; i < n; i++) {
            array[i] = unif(gen);
        }
    }
};

template<typename T>
void print(const Range<T>& obj) {
    std::cout << "(";

    for (size_t i = 0; i < obj.n; i++) {
        std::cout << obj.array[i] << ", ";
    }

    std::cout << ")" << std::endl;
}

int main() {
    Range<double> r1(0, 10, 5);
    print(r1);

    Range<float> r2(-5.5f, 5.5f, 3);
    print(r2);

    Range<char> r3('A', 'B', 10);
    print(r3);

    return 0;
}
