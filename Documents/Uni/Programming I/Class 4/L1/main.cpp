#include <iostream>
#include <string>

template<typename T>
std::string Type(T obj) {return "It isn't a pointer";}

template<typename T>
std::string Type(T* obj) {return "It is a pointer";}

template<>
std::string Type<int>(int obj) {return "It is an int, not a pointer";}

template<>
std::string Type<int>(int* obj) {return "It is an int pointer";}

int main() {
    int x = 3;
    int* p = &x;
    double d = 4.5;

    std::cout << Type(x) << std::endl;  // Especialización (int)
    std::cout << Type(p) << std::endl;  // Especialización (int*)
    std::cout << Type(d) << std::endl;  // Plantilla Base Original (T)
    std::cout << Type(&d) << std::endl; // Sobrecarga (T*)

    return 0;
}
