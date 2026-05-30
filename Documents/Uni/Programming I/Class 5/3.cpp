#include <cmath>
#include <cstdlib>
#include <ctime>
#include <forward_list>
#include <iostream>

bool isPrime(int n) {
    if (n <= 1) {return false;}
    if (n == 2) {return true;}
    else {
        for (int i = 2; i <= std::sqrt(n); i++) if (n % i == 0) {return false;}
    }
    return true;
}

int main() {
    std::forward_list<int> fl;

    srand(std::time(nullptr));

    for (int i = 0; i < 100; i++) {
        int num = rand() % 98 + 1;

        fl.push_front(num);
    }

    for (auto x : fl) {
        std::cout << x << " ";
    }

    std::cout <<  "\n";

    fl.remove_if([](int x) {return isPrime(x);});

    for (auto x : fl) {
        std::cout << x << " ";
    }

    std::cout <<  "\n";
    return 0;
}
