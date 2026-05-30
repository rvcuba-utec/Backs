#include <cmath>
#include <iostream>

struct power {
    int value;
    power(int _value) : value(_value) {}

    int operator() (int val) {
        return std::pow(value, val);
    }
};

int main() {
    power a(3);
    std::cout << a(3) << std::endl;
    return 0;
}
