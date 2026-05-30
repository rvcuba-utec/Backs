#include <iostream>
#include <cmath>
#include <vector>
#include <algorithm>

double x3(double x) {
    return x*x*x;
}

double ln(double x) {
    return std::log(x);
}

double derivative(double (*f)(double), double x0) {
    double h = 1 * std::exp(-6);
    double df = ( f(x0+h) - f(x0) ) / h;
    return df;
}

void bubbleSort(std::vector<int>& arr, bool (*F)(int, int)) {
    int n = arr.size();
    for (int i = 0; i < n - 1; ++i) {
        for (int j = 0; j < n - i - 1; ++j) {
            if (F(arr[j], arr[j + 1])) {
                std::swap(arr[j], arr[j + 1]);
            }
        }
    }
}

struct Rec {
    int a, b;
    Rec(int _a, int _b): a(_a), b(_b) {}
};

bool option1(int a, int b) {return a > b;}
bool option2(int a, int b) {return a < b;}
bool option3(int a, int b) {return std::abs(a) < std::abs(b);}

int main() {

    std::cout << derivative(x3, 2) << std::endl;
    std::cout << derivative(ln, M_E) << std::endl;
    std::cout << derivative([](double x) { return sin(x); }, 3.14159265358/4) << std::endl;
    return 0;
}
