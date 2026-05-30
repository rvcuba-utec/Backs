#programming #genericProgramming
## Definition
Just like the [[Static Variables]] a static method is a method that belongs to the class itself

- You can call it by `ClassName::methodName()` without the necessity of creating an object.
- You cannot use the `this` pointer

```c++
class MathHelper {
public:
    // Regular (non-static) function: needs an object, can access instance data
    int add(int a, int b) { return a + b; }

    // Static function: belongs to the class, no object needed
    static int multiply(int a, int b) { return a * b; }
    
    // Static function accessing a static variable
    static int getMultiplier() { return defaultMultiplier; }

private:
    static int defaultMultiplier; // static variable
};

// Definition of static variable
int MathHelper::defaultMultiplier = 2;

int main() {
    // ✅ Correct: Calling static function directly
    cout << MathHelper::multiply(3, 4) << endl;        // Outputs: 12
    cout << MathHelper::getMultiplier() << endl;       // Outputs: 2

    // ❌ Compiler Error: Static function cannot access non-static members
    // MathHelper::add(3, 4); // This would fail if called via class name

    return 0;
}
```

## Static Factory Methods
The goal of this is to create objects using the static methods

```c++
class Point {
private:
    int x, y;
    // Constructor can be private/protected to force use of factory
    Point(int x, int y) : x(x), y(y) {}

public:
    // Static factory method
    static Point create(int x, int y) {
        if (x < 0 || y < 0) {
            // Handle error or throw
        }
        return Point(x, y); // Calls the private constructor
    }
};

int main() {
    Point p = Point::create(10, 20); // ✅ Creates object via static function
    return 0;
}
```