#include <iostream>
#include <concepts>

template<typename T>
concept Printable = requires(const T& a) {
    { std::cout << a } -> std::same_as<std::ostream&>;
};

template<Printable T>
void print(T value) {
    std::cout << value << std::endl;
}

int main() {
    print(42);
    print(3.14);
    print("Hello, World!");
    return 0;
}
