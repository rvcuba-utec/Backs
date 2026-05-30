#programming 

## Definition
It's simply a class or struct that overloads the operator `()`, so i can create it and call it using the same `()`.

```cpp
#include <cmath>
#include <iostream>

struct power {
    int value;
    power(int _value) : value(_value) {}

    int operator() (int val) {
        return std::pow(value, val);
    }
};

int main() {
    power a(3);
    std::cout << a(3) << std::endl;
    return 0;
}
```
