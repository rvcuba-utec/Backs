#include <iostream>
#include <cstdlib>
#include <ctime>
#include <vector>
#include <algorithm>

int main() {

    std::srand(std::time(nullptr));

    std::vector<int> vec(10);

    std::generate(vec.begin(), vec.end(), [](){return rand() % 99 + 1;});
    std::for_each(vec.begin(), vec.end(), [](int x){std::cout << x << " ";});
    std::cout << "\n";

    int max = 0;
    for (std::vector<int>::iterator it = vec.begin(); it != vec.end(); ++it) {
        if (max < *it) max = *it;
    }

    std::cout << max << std::endl;

    int avg = 0;
    std::for_each(vec.begin(), vec.end(), [&avg](int x){avg += x;});

    std::cout << avg/10.0 << "\n";

    return 0;
}
