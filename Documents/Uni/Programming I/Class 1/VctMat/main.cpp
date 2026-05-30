#include <cstdlib>
#include <ctime>
# include <iostream>
#include <ostream>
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

    friend class Mat2d;
    friend void print(const VectorND& vect);

    double module() {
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

class Mat2d {
    int** matrix = nullptr;
    int rows, cols;

    public:
    Mat2d(): Mat2d(3,3) {}
    Mat2d(int n): Mat2d(n,n) {}
    Mat2d(VectorND& vct): rows(vct.size), cols(vct.size), matrix(new int*[vct.size]) {
        for (int i = 0; i < rows; i++) {
            matrix[i] = new int[vct.size];
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = vct.array[j];
            }
        }
    }
    Mat2d(int r, int c): rows(r), cols(c), matrix(new int*[r]) {
        for (int i = 0; i < rows; i++) {
            matrix[i] = new int[cols];
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = rand() % 10;
            }
        }
    }
    ~Mat2d() {
        for(int i = 0; i < rows; i++) {
            delete[] matrix[i];
        }
        delete [] matrix;
        matrix = nullptr;
    }
    friend std::ostream& operator<< (std::ostream& os, const Mat2d& mat);
};

std::ostream& operator<< (std::ostream& os, const Mat2d& mat) {
    for (int i = 0; i < mat.rows; i++) {
        for (int j = 0; j < mat.cols; j++) {
            os << mat.matrix[i][j] << ", ";
        }
        os << std::endl;
    }
    return os;
}

void print(const Mat2d& mat) {
    std::cout << mat;
}

int main() {
    std::srand(std::time(nullptr));

    VectorND vct = VectorND();
    Mat2d mt1 = Mat2d(vct);
    print(mt1);
    return 0;
}
