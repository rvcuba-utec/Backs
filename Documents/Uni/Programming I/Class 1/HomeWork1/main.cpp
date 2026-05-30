#include <cstddef>
#include <vector>

class Tensor {
    double* array = nullptr;
    std::vector<std::size_t> dimensions;

    public:
    Tensor(const std::vector<std::size_t>& shape, const std::vector<double>& values): dimensions(shape) {
        int value = 1;
        for(size_t i : shape) {
            value *= i;
        }
        array = new double[value];
    }

    ~Tensor() {
        delete[] array;
    }


};

int main(){
    return 0;
}
