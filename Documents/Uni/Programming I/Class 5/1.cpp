#include <vector>
#include <list>
#include <forward_list>
#include <array>
#include <string>
#include <iostream>

int main() {
    std::vector<int> v = {1, 2, 3, 4, 5};
    std::list<int> l = {1, 1, 1, 2, 3, 4, 5};
    std::forward_list<int> fl = {1, 2, 3, 4, 5};
    std::array<int, 5> a = {1, 2, 3, 4, 5};
    std::string s = "Hello";

    std::cout << l.front() << std::endl;
    l.remove(1);
    fl.insert_after(fl.begin(),2);

    for (auto i : v) {
        std::cout << i << " ";
    }
    std::cout << std::endl;

    for (auto i : l) {
        std::cout << i << " ";
    }
    std::cout << std::endl;

    for (auto i : fl) {
        std::cout << i << " ";
    }
    std::cout << std::endl;

    for (auto i : a) {
        std::cout << i << " ";
    }
    std::cout << std::endl;

    for (auto i : s) {
        std::cout << i << " ";
    }
    std::cout << std::endl;

    return 0;
}
