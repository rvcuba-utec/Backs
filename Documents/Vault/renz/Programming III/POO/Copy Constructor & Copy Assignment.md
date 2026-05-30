When you have an object and want to **duplicate** it, C++ calls one of two things depending on the situation.

## Copy Constructor
Called when a **new object is created from an existing one**:

```cpp
std::string a = "hello";
std::string b = a;        // copy constructor — b is a new object, copied from a
std::string c(a);         // same thing, different syntax
```

## Copy Assignment Operator
Called when you assign to an **already existing object**:

```cpp
std::string a = "hello";
std::string b = "world";  // b already exists
b = a;                    // copy assignment — b exists, we're overwriting it
```

---

## What they look like in a class
Let's use a simple class that manages a heap-allocated array:

```cpp
class Buffer {
public:
	int* code; // pointer to an int
    int* data; // dynamic array
    int size;

    // Constructor
    Buffer(int s, int c) : size(s), data(new int[s]), code(new int(c)) {}

    // Destructor
    ~Buffer() { delete[] data; delete code;}

    // Copy constructor
    Buffer(const Buffer& other)           // takes a const lvalue reference
        : size(other.size),
        data(new int[other.size]),
        code(new int(*other.code))        // *other.code = *(other.code) {
        std::copy(other.data, other.data + size, data);
    }

    // Copy assignment
    Buffer& operator=(const Buffer& other) {  // returns reference to self
        if (this == &other) return *this;     // guard against self-assignment!
        delete[] data;                        // free old memory
        size = other.size;
        data = new int[size];
        std::copy(other.data, other.data + size, data);
        return *this;
    }
};
```

For the **Copy Assignment** we use the [[Function copy()|Function std::copy()]], I have to use it in dynamic arrays (`std::copy(other.data, other.data + size, data)`) or raw pointers (`ptr = new int(*other.ptr)`), for things like STL containers is not necessary

---

### Why do we need to define them manually?
If you don't, C++ generates default ones — but they do a **shallow copy**:

```cpp
// what the compiler generates by default:
Buffer(const Buffer& other) : size(other.size), data(other.data) {}
//                                                    ^^^^^^^^^^^
//                                copies the POINTER, not the actual data!
```

```cpp
Buffer a(5);
Buffer b = a;   // b.data and a.data point to the same array!
// when both destructors run → double delete 💥 crash
```

---

> [!warning] Common mistakes:
> 1. Forgetting the self-assignment guard:
> 
> ```cpp
> Buffer& operator=(const Buffer& other) {
>     delete[] data;        // if other IS this, you just deleted your own data!
>     data = new int[...];  // now reading from freed memory 💥
> }
> ```
> 
> 2. Forgetting to return `*this` in assignment:
> 
> ```cpp
> // without return *this, chaining breaks:
> a = b = c;  // ❌ won't work correctly
> ```

---

The natural question should be: *what if the object we're copying from is a temporary that's about to be destroyed anyway* — why do all that expensive copying?