#include <iostream>
#include <concepts>

template<typename T>
concept Printable = requires (T a) {
    {std::cout << a} -> std::convertible_to<T>;
};

template<typename T>
void dispatch(T val) {
    std::cout << "Primary: " << val << std::endl;
}

void dispatch(double val) {
    std::cout << "Overload: " << val << std::endl;
}

template<>
void dispatch<int>(int val) {
    std::cout << "Specialization: " << val << std::endl;
}

int main() {
    dispatch(42);
    dispatch(3.14);
    dispatch(42.0f);
    dispatch<float>(42.0f);
    return 0;
}
