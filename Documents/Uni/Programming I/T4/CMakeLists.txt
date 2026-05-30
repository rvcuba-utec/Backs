cmake_minimum_required(VERSION 3.10)
project(OrdenarFast)

set(CMAKE_CXX_STANDARD 17)

# -march=native: enables AVX2 on this i5-10300H, allows vectorised key computation
# -funroll-loops: lets the compiler unroll the hot inner loops
# -ffast-math: safe here — the sort uses only bit-manipulation, no float arithmetic
# -flto: link-time optimisation for better inlining across TUs
set(CMAKE_CXX_FLAGS "-O3 -march=native -mtune=native -funroll-loops -ffast-math -flto")

find_package(OpenMP REQUIRED)
add_executable(ordenar main.cpp)
target_link_libraries(ordenar OpenMP::OpenMP_CXX)
