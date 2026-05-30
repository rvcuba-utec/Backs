#include <iostream>

template<typename T>
T myMax(T a, T b) {
    return (a > b) ? a : b;
}


int main() {
    int x = 5, y = 10;
    int maxInt = myMax(x, y);
    std::cout << "The maximum of " << x << " and " << y << " is " << maxInt << std::endl;

    double m = 3.14, n = 2.71;
    double maxDouble = myMax(m, n);
    std::cout << "The maximum of " << m << " and " << n << " is " << maxDouble << std::endl;

    return 0;
}
