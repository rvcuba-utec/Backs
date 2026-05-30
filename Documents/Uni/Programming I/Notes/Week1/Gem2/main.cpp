#include <algorithm>
#include <cstddef>

class ColorPalette {
    int* colors = nullptr;
    std::size_t numColors;

    public:
    // Default
    ColorPalette(const size_t& n): numColors(n), colors(new int[n]) {std::fill(colors, colors+numColors, 0);}
    // Copy Constructor
    ColorPalette(const ColorPalette& other): numColors(other.numColors), colors(new int[other.numColors]) {std::copy(other.colors, other.colors + other.numColors, colors);}
    // Move Constructor
    ColorPalette(ColorPalette&& other): numColors(other.numColors), colors(other.colors) {other.numColors = 0; other.colors = nullptr;}
    // Destructor
    ~ColorPalette() {delete [] colors;}

    // Copy Operator
    ColorPalette& operator= (const ColorPalette& other) {
        if (this == &other) {return *this;}
        delete [] colors;

        numColors = other.numColors;

        colors = new int[other.numColors];
        std::copy(other.colors, other.colors + other.numColors, colors);
        return *this;
    }

    // Move Operator
    ColorPalette& operator= (ColorPalette&& other) {
        if (this == &other) {return *this;}
        delete [] colors;

        numColors = other.numColors;
        colors = other.colors;

        other.colors = nullptr;
        other.numColors = 0;
        return *this;
    }

};

int main() {
    return 0;
}
