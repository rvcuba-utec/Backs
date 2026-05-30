#include <iostream>

template <typename T>
class ValueHolder {
    private:
    T value;

    public:
    ValueHolder(T _value): value(_value) {}

    T getValue() const;
    bool isNegative() const;
};

template<typename T>
T ValueHolder<T>::getValue() const {
    return this->value;
}

template<typename T>
bool ValueHolder<T>::isNegative() const {
    if (this->value < 0)
        return true;
    else
        return false;
}

int main() {
    ValueHolder<int> intHolder(5);
    std::cout << "Value: " << intHolder.getValue() << std::endl;
    std::cout << "Is Negative: " << std::boolalpha << intHolder.isNegative() << std::endl;

    ValueHolder<double> doubleHolder(-3.14);
    std::cout << "Value: " << doubleHolder.getValue() << std::endl;
    std::cout << "Is Negative: " << std::boolalpha << doubleHolder.isNegative() << std::endl;

    return 0;
}
