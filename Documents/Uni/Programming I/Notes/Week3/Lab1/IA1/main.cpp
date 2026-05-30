#include <concepts>
#include <iostream>
#include <ostream>
#include <vector>

template<typename T>
concept Addable = requires (T a, T b) {
    {a + b} -> std::same_as<T>;
};

template<typename T>
concept Substractable = requires (T a, T b) {
    {a - b} -> std::same_as<T>;
};

template<typename T>
concept Comparable = requires (T a, T b) {
    a < b;
};

template<typename T>
concept Streamable = requires (T a) {
    {std::cout << a} -> std::convertible_to<std::ostream&>;
};

template<typename T>
concept Aggregatable = Addable<T> && Substractable<T> && Comparable<T> && Streamable<T>;

template <Aggregatable T>
class Acumulator {
    std::vector<T> array;

    public:
    void push(T val) {
        array.push_back(val);
    }

    T sum() const {
        T res = 0;
        for (int i = 0; i < array.size(); i++) {
            res += array[i];
        }
        return res;
    }

    T min() const {
        T res = array[0];
        for (int i = 0; i < array.size(); i++) if (res >= array[i]) res = array[i];
        return res;
    }

    T max() const {
        T res = array[0];
        for (int i = 0; i < array.size(); i++) if (res <= array[i]) res = array[i];
        return res;
    }
};
