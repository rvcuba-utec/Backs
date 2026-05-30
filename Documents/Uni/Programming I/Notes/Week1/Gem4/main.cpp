#include <algorithm>
#include <cstddef>
#include <iostream>
#include <ostream>

class ImageMatriz {
    public:
    int** matrix;
    size_t rows, cols;

    friend std::ostream& operator<< (std::ostream& os, const ImageMatriz& obj);

    // Default constructor
    ImageMatriz(size_t r, size_t c): rows(r), cols(c), matrix(new int*[r]) {
        for (int i = 0; i < rows; i++) {
            matrix[i] = new int[cols];
            std::fill(matrix[i], matrix[i] + cols, 0);
        }
    }
    // Copy Constructor
    ImageMatriz(const ImageMatriz& other): rows(other.rows), cols(other.cols), matrix(new int*[other.rows]) {
        for (int i = 0; i < rows; i++) {
            matrix[i] = new int[cols];
            std::copy(other.matrix[i], other.matrix[i] + other.cols, matrix[i]);
        }
    }
    // Move Constructor
    ImageMatriz(ImageMatriz&& other): rows(other.rows), cols(other.cols), matrix(other.matrix) {
        other.rows = 0;
        other.cols = 0;

        other.matrix = nullptr;
    }

    // Copy Operator
    ImageMatriz& operator= (const ImageMatriz& other) {
        if (this == &other) {return *this;}
        for (int i = 0; i < rows; i++) { delete [] matrix[i]; }
        delete [] matrix;

        rows = other.rows;
        cols = other.cols;
        matrix = new int*[rows];
        for(int i = 0; i < rows; i++) {
            matrix[i] = new int[cols];
            std::copy(other.matrix[i], other.matrix[i] + other.cols, matrix[i]);
        }

        return *this;
    }

    // Move Operator
    ImageMatriz& operator= (ImageMatriz&& other) {
        if (this == &other) { return *this; }
        for (int i = 0; i < rows; i++) { delete [] matrix[i]; }
        delete [] matrix;

        rows = other.rows;
        cols = other.cols;
        matrix = other.matrix;

        other.matrix = nullptr;
        other.rows = 0;
        other.cols = 0;

        return *this;
    }

    ~ImageMatriz() {
        for (int i = 0; i < rows; i++) {delete [] matrix[i];}
        delete [] matrix;
    }
};

std::ostream& operator<< (std::ostream& os, const ImageMatriz& obj) {
    if (obj.matrix == nullptr) {
        os << "[ Null Matrix ]" << std::endl;
        return os;
    }
    os << "[ " << std::endl;
    for (int i = 0; i < obj.rows; i++) {
        for (int j = 0; j < obj.cols; j++) {
            os << "  " << obj.matrix[i][j] << ", ";
        }
        os << std::endl;
    }
    os << "]" << std::endl;
    return os;
}

int main() {
    ImageMatriz obj1(3,4);
    ImageMatriz obj2(std::move(obj1));
    std::cout << obj1 << obj2;
    obj2 = std::move(obj1);
    std::cout << obj2;
    return 0;
