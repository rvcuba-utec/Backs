#include <iostream>

template<typename... Ts>
void countArgs(Ts... args) {
    std::cout << sizeof...(args) << std::endl;
}

int main() {
    countArgs();
    countArgs(42);
    countArgs(12, "hola", 'C', 12.5f);
}
