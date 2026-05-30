#include <cstddef>
#include <iostream>
#include <utility>

template<typename... Ts, std::size_t... Is>
auto alternatingSum(std::index_sequence<Is...>, Ts...args) {
    return (... + (( Is % 2 == 0 ? 1 : -1 ) * args * args));
}

template<typename... Ts>
void foo(Ts... args) {
    std::cout << alternatingSum(std::make_index_sequence<sizeof... (args)>{}, args...) << std::endl;
}

int main() {
    foo(1,2,4);
    return 0;
}
