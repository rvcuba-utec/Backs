#programming

## Definition
It's a callable (object that can be invoked using parentheses), you could give them a [[Lambda Function]]

```cpp
int sum(int x1, int x2) {return x1 + x2;}

void calculator(int (*f)(int, int), int x1, int x2) {
    std::cout << f(x1, x2) << std::endl;
}

int main() {
    calculator(sum, 1, 2);
    return 0;
}
```

