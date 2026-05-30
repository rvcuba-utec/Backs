#include <algorithm>
#include <cstddef>

class DataBuffer {
    int* data;
    std::size_t size;

    public:
    // Default Constructor
    DataBuffer(size_t s): size(s), data(new int[s]) {
        for (int i = 0; i < size; i++) {data[i] = 0;}
    }

    // Copy Constructor
    DataBuffer(const DataBuffer& other): size(other.size), data(new int[other.size]) {std::copy(other.data, other.data + other.size, data);}

    // Move Constructor
    DataBuffer(DataBuffer&& other): size(other.size), data(other.data) {other.size = 0; other.data = nullptr;}

    // Destructor
    ~DataBuffer() {delete [] data;}

    // Copy Operator
    DataBuffer& operator= (const DataBuffer& other) {
        if (this == &other) {return *this;}
        delete[] data;

        size = other.size;

        data = new int[other.size];
        std::copy(other.data, other.data + other.size, data);

        return *this;
    }

    // Move Operator
    DataBuffer& operator= (DataBuffer&& other) {
        if (this == &other) {return *this;}
        delete[] data;

        size = other.size;
        data = other.data;

        other.data = nullptr;
        other.size = 0;

        return *this;
    }
};

int main() {
    return 0;
}
