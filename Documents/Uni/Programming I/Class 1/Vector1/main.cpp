#include <cstdlib>
#include <iostream>
#include <cmath>

class VectorND {
    int size;
    int* array = nullptr;

    public:
    VectorND(): VectorND(3) {}
    VectorND(int n): size(n), array(new int[n]){
        for (int i = 0; i < size; i++) {
            array[i] = rand() % 10;
        }
    }
    ~VectorND() {
        delete[] array;
        array = nullptr;
    }

    friend void print(const VectorND& vect);

    int module() {
        int sum = 0;
        for (int i = 0; i < size; i++) {
            sum += array[i] * array[i];
        }
        return std::sqrt(sum);
    }
};

void print(const VectorND& vect) {
    for (int i = 0; i < vect.size; i++) {
        std::cout << vect.array[i] << ", ";
    }
    std::cout << std::endl;
}

int main() {
    VectorND vect = VectorND();
    print(vect);
    return 0;
}
