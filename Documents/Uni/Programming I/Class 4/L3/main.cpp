#include <cmath>
#include <iostream>

template<typename... Ts>
double norm2(Ts... args) {
    return std::sqrt((0.0 + ... + (args*args)));
};

int main() {
    std::cout << norm2(0.4,0.3) << std::endl;
    return 0;
}
