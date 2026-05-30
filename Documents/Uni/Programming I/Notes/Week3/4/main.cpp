#include <iostream>

template<typename T>
void describe(T value) {
    std::cout << "Generic value: [" << value << "]" << std::endl;
}

template<>
void describe<bool>(bool value) {
    if (value) {
        std::cout << "Boolean: [true]" << std::endl;
    } else {
        std::cout << "Boolean: [false]" << std::endl;
    }
}

int main() {
    describe(42);
    describe(3.14);
    describe(true);
    describe(false);

    return 0;
}
