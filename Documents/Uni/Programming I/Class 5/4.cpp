#include <cstdlib>
#include <ctime>
#include <forward_list>
#include <iostream>

void push_back(std::forward_list<int>& fl, int value) {
    if (fl.empty()) {
        fl.insert_after(fl.before_begin(), value);
        return;
    }

    for (std::forward_list<int>::iterator it = fl.begin(); it != fl.end(); ++it) {
        if (std::next(it) == fl.end()) {fl.insert_after(it, value); break;}
    }
}

int main() {
    std::forward_list<int> fl;

    srand(std::time(nullptr));

    for (int i = 0; i < 10; i++) {
        int num = rand() % 98 + 1;

        fl.push_front(num);
    }

    for (auto x : fl) {
        std::cout << x << " ";
    }

    std::cout <<  "\n";

    push_back(fl, 10);

    for (auto x : fl) {
        std::cout << x << " ";
    }

    std::cout <<  "\n";

    return 0;
}
