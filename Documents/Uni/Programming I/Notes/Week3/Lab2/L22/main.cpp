#include <cmath>
#include <cstddef>
#include <vector>
#include <random>
#include <iostream>

template<int Power, >
class Polynomial {

    std::vector<int> array;

    public:
    Polynomial() {
        array.resize(Power + 1);

        std::random_device rd;
        std::mt19937 gen(rd());
        std::uniform_int_distribution<> distr(1, 9);

        for (int i = 0; i <= Power; i++) {
            array[i] = distr(gen);
        }
    }

    void print() {
        for (int i = Power; i >= 0; i--) {
            std::cout << array[Power-i];
            if (i != 0) std::cout << "x^" << i << " + ";
        }
        std::cout << std::endl;
    }

    int evaluate(int a) {
        int result = 0;
        for (int i = Power; i >= 0; i--) {
            result += array[Power-i] * std::pow(a,i);
        }
        return result;
    }
};

int main() {
    Polynomial<3> p1;
    p1.print();
    std::cout << "p1 evaluated at x = 2: " << p1.evaluate(2) << std::endl;

    Polynomial<5> p2;
    p2.print();
    std::cout << "p2 evaluated at x = 3: " << p2.evaluate(3) << std::endl;
}
