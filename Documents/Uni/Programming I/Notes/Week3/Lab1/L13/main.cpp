#include <iostream>
#include <stdexcept>
#include <concepts>

template<typename T>
concept Arithmetic =
    requires(T a, T b) {
        {a + b} -> std::same_as<T>;
        {a - b} -> std::same_as<T>;
        {a * b} -> std::same_as<T>;
        {a / b} -> std::same_as<T>;
    };

template<typename T>
class Pair {
    T a, b;

    public:
    template<typename U>
    friend void print(const Pair<U>& obj);
    Pair(T _a, T _b): a(_a), b(_b) {}

    T addition() {return a+b;}
    T subtraction() {return a-b;}
    T multiplication() {return a*b;}
    T division() {
        if (b == 0) {throw std::runtime_error("Division by 0");}
        return a/b;
    }
};

template<typename T>
void print(const Pair<T>& obj) {
    std::cout << "(" << obj.a << ", " << obj.b << ")" << std::endl;
}

int main() {
    Pair<int> pair1(5, 3);
    print(pair1);
    std::cout << "Addition: " << pair1.addition() << std::endl;
    std::cout << "Subtraction: " << pair1.subtraction() << std::endl;
    std::cout << "Multiplication: " << pair1.multiplication() << std::endl;
    std::cout << "Division: " << pair1.division() << std::endl;

    Pair<double> pair2(10.5, 3.2);
    print(pair2);
    std::cout << "Addition: " << pair2.addition() << std::endl;
    std::cout << "Subtraction: " << pair2.subtraction() << std::endl;
    std::cout << "Multiplication: " << pair2.multiplication() << std::endl;
    std::cout << "Division: " << pair2.division() << std::endl;

    try {
        Pair<int> pair3(5, 0);
        print(pair3);
        std::cout << "Division: " << pair3.division() << std::endl;
    } catch (const std::runtime_error& e) {
        std::cerr << "Error: " << e.what() << std::endl;
    }

    return 0;
}
