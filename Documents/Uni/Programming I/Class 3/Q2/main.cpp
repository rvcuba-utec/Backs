#include <iostream>

template<typename T>
class Box {
    T data;

    public:
    Box(T _data) : data(_data) {}

    template<typename U>
    friend void inspect(const Box<U>& obj);
};

template<typename U>
void inspect(const Box<U>& obj) {
    std::cout << "Box contains: " << obj.data << std::endl;
}

int main() {
    Box<int> box(42);
    inspect(box);
    return 0;
}
