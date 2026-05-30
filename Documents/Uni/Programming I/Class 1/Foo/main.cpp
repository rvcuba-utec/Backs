#include <iostream>
#include <ostream>

class Foo {
    int* ptr = nullptr;

    public:
    Foo(int integer): ptr(new int(integer)) {std::cout << "Default Constructor: " << *ptr << std::endl;}

    // Copy Constructor
    Foo(const Foo& other): ptr(new int(*other.ptr)) {std::cout << "Copy Constructor: " << *ptr << std::endl;}

    // Move Constructor
    Foo(Foo && other): ptr(other.ptr) {other.ptr = nullptr; std::cout << "Move Constructor: " << *ptr << std::endl;}

    ~Foo() {
        std::cout << "Destructor : ";
        if (ptr != nullptr) {std::cout << *ptr << std::endl;}
        else {std::cout << "nulltpr" << std::endl;}
        delete ptr;
        ptr = nullptr;
    }
};

int main() {
    Foo obj1(4);
    Foo obj2(obj1);
    Foo obj3(std::move(obj1));

    return 0;
}
