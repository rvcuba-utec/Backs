#include <iostream>

template<typename T> class Box;
template<typename T> void inspect(const T& obj);

template<typename T>
class Box {
    T data;

    public:
    friend void inspect<Box<T>>(const Box<T>& obj);

    Box(T _data) : data(_data) {}
};

template<typename T>
void inspect(const T& obj) {
    std::cout << obj.data << std::endl;
}

int main() {
    Box<int> intBox(10);
    inspect(intBox);

    Box<double> doubleBox(3.14);
    inspect(doubleBox);

    Box<std::string> stringBox("Hello");
    inspect(stringBox);

    return 0;
}
