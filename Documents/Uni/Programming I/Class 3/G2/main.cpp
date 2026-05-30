#include <iostream>
#include <concepts>
#include <type_traits>

template<typename T>
concept Numeric = std::is_arithmetic_v<T>;

template<Numeric T>
class Storage {
    T value;
    public:
    Storage(T _value) : value (_value) {}

    T squared() {return value * value;}
};


int main() {
    Storage<int> s1(5);
    Storage<double> s2(3.14);

    std::cout << "s1 squared: " << s1.squared() << std::endl;
    std::cout << "s2 squared: " << s2.squared() << std::endl;

    return 0;
}
