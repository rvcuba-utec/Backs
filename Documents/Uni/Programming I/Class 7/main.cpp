#include <iostream>
#include <cmath>
#include <vector>

void Search(std::vector<int> array) {
    for (int i, j = 0; i < j;) {
        if (array[i] + array[j] == 10) {std::cout << i << ", " << j << std::endl;}
        else if (array[i] + array[j] < 0) {i++;}
        else {j--;}
    }
}

int main() {
    std::vector<int> a = {1,2,3,4,5,6,7,8,9,10};
    Search(a);

    return 0;
}
