#include <iostream>

int sum(int x1, int x2) {return x1 + x2;}
int substraction(int x1, int x2) {return x1 - x2;}

void calculator(int (*f)(int, int), int x1, int x2) {
    std::cout << f(x1, x2) << std::endl;
}

int main() {
    calculator(sum, 1, 2);
    calculator(substraction, 3, 4);
    return 0;
}
