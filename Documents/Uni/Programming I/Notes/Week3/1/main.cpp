#include <iostream>
#include <ostream>

template<typename T1, typename T2>
void printLarger(T1 x, T2 y) {
    if ( x == y ) {std::cout << "Equal" << std::endl;}
    else {std::cout << ((x > y) ? x : y) << std::endl;}
}

int main() {
    printLarger<int, float>(1,1.0);
    printLarger<float, int>(14.65,3);
    printLarger<float, float>(5.5,3.5);
    return 0;
}