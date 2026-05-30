#include <cstdlib>
# include <iostream>
#include <ostream>

class Mat2d {
    int** matrix = nullptr;
    int rows, cols;

    public:
    Mat2d(): Mat2d(3,3) {}
    Mat2d(int n): Mat2d(n,n) {}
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
    Mat2d mt1 = Mat2d();
    print(mt1);
    return 0;
}
