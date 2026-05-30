#include <iostream>
template<typename... Ts>
auto sumAll(Ts... args) {
    return (... + args);
}

template<typename... Ts>
void printAll(Ts... args) {
    (std::cout << ... << args);
}

int main() {
    std::cout << sumAll(34, 43.2) << std::endl;
    printAll("JUan", 'C', 1);
}
