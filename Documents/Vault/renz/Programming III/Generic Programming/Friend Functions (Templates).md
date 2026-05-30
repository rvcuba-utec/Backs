#programming #genericProgramming
## Definition
Friend as defined is to concede access to private parts of in this case [[Template Classes]]. With templates, the syntax changes.

In general we have some options about creating a friend function
### Creating the function inside the Class
In this case when I instantiate, the compiler creates the function (The simplest way), since the function is inside the template class it is not necessary to put `<T>`.

```c++
template<typename T>
class Pair {
    T a, b;

    public:
    friend void print(const Pair<T>& obj) {
	    std::cout << "(" << obj.a << ", " << obj.b << ")" << std::endl;
    }
    Pair(T _a, T _b): a(_a), b(_b) {}

    T add() {return a+b;}
};
```

### Creating the function outside the Class
#### Define it before the Class
When we do this, even tho it may seem circular. 

```c++
template<typename T>
class Pair;

template<typename T>
void print(const Pair<T>& obj);

template<typename T>
class Pair {
    T a, b;

    public:
    friend void print<T>(const Pair<T>& obj);
    Pair(T _a, T _b): a(_a), b(_b) {}

    T add() {return a+b;}
};

template<typename T>
void print(const Pair<T>& obj) {
	std::cout << "(" << obj.a << ", " << obj.b << ")" << std::endl;
}
```

#### Define it after the Class
It's I believe the best to do it outside the class

```c++
template<typename T>
class Pair {
    T a, b;

    public:
    template<typename U>
    friend void print(const Pair<U>& obj);
    Pair(T _a, T _b): a(_a), b(_b) {}

    T add() {return a+b;}
};

template<typename T>
void print(const Pair<T>& obj) {
	std::cout << "(" << obj.a << ", " << obj.b << ")" << std::endl;
}
```
### Case 1: (Without <>)
- **What it does:** For *every* `Box<T>` you instantiate, the compiler generates a **brand-new, non-template function** specific to that type.
- **When to use:** When the friend logic is simple, self-contained, and doesn't need to be shared across types. This is the **most common** pattern in practice.
- **Example:**
```cpp
template<typename T>
class Box {
    T value;
public:
    Box(T v) : value(v) {}
    // Generates: void inspect(Box<int>), void inspect(Box<double>), etc.
    friend void inspect(Box<T> b) {
        std::cout << "Value: " << b.value << "\n";
    }
};
// You can call it immediately. No extra declarations needed.
```

### Case 2: (With <>)
- **What it does:** Explicitly binds `Box<T>` to a **pre-declared function template specialization**. The function must already exist as a template elsewhere.
- **When to use:** When the friend function has complex, reusable template logic that you don't want to redefine per class instantiation.
- **Example:**
```cpp
// 1️ Forward declare the function template FIRST
template<typename T> class Box;
template<typename T> void inspect(Box<T> b);

template<typename T>
class Box {
    T value;
public:
    Box(T v) : value(v) {}
    // Explicitly binds Box<int> → inspect<int>, Box<double> → inspect<double>
    friend void inspect<T>(Box<T> b);
};

// 2️ Define the template ONCE
template<typename T>
void inspect(Box<T> b) {
    std::cout << "Template friend: " << b.value << "\n";
}
```

### Quick Decision: When to use `< >` on friend functions?
| Syntax                        | Creates                             | Requires Forward Declaration? | Best For                                    |
| ----------------------------- | ----------------------------------- | ----------------------------- | ------------------------------------------- |
| `friend void f(Box<T> b);`    | New non-template function per `T`   | No                            | Simple, inline friends (e.g., `operator<<`) |
| `friend void f<T>(Box<T> b);` | Binds to existing function template | Yes                           | Reusable, cross-type template logic         |
