#include <cmath>
#include <cstddef>
#include <iostream>
#include <type_traits>
#include <utility>

template<typename T>
concept Arith = std::is_arithmetic_v<T>;

template<size_t... Is, Arith... Ts>
auto sumScalated(std::index_sequence<Is...>, double x, Ts... args) {
    return (0.0 + ... + (args * std::pow(x, Is)));
}

template<Arith... Ts>
double poly(double x, Ts... args) {
    return sumScalated(std::make_index_sequence<sizeof...(args)>{}, x, args...);
}

int main() {
    std::cout << poly(2.0, 1, 3, 2) << std::endl;     // 1 + 3*2 + 2*2² = 1 + 6 + 8 = 15.0
    std::cout << poly(3.0, 5, 0, -1) << std::endl;    // 5 + 0*3 + (-1)*3² = 5 + 0 - 9 = -4.0
    std::cout << poly(1.5) << std::endl;              // 0.0 (empty pack)
    std::cout << poly(2.0, 0.5f, 1.5) << std::endl;   // 0.5 + 1.5*2 = 3.5 (mixed float/int)
    return 0;
}
