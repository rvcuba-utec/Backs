Same structure as copy — but instead of duplicating, we **steal and nullify**.

## Move Constructor
Called when a **new object is created from an rvalue**:

```cpp
Buffer(Buffer&& other)        // takes an rvalue reference — "I can steal from this"
    : size(other.size), data(other.data) {  // steal the pointer
    other.data = nullptr;     // nullify the source — critical!
    other.size = 0;
}
```

### Without dynamic arrays
The constructor should add `std::move()` to the [[lvalues and rvalues|lvalues]] that the object might have, that are not **pointers**
or **dynamic arrays**.

```cpp
class Person {
	int* code; // pointer to an int
    int age;
    std::string name;
    std::vector<int> scores;
};

Person(Person&& other)
    : code(other.code), // for pointers to an int same as rvalues
	  age(other.age),
      name(std::move(other.name)),
      scores(std::move(other.scores)) {
    other.code = nullptr;
    other.age = 0;  // optional — int has no resources to steal
}
```

## Move Assignment
Called when assigning an rvalue to an **already existing object**:

```cpp
Buffer& operator=(Buffer&& other) {
    if (this == &other) return *this;  // self-assignment guard
    delete[] data;                     // free OUR current memory first
    data = other.data;                 // steal
    size = other.size;
    other.data = nullptr;              // nullify the source
    other.size = 0;
    return *this;
}
```

---

## The full class together
Now let's see all 5 special functions in one place:

```cpp
class Buffer {
public:
    int* data;
    int size;

    // Constructor
    Buffer(int s) : size(s), data(new int[s]) {}

    // Destructor
    ~Buffer() { delete[] data; }

    // Copy constructor
    Buffer(const Buffer& other)
        : size(other.size), data(new int[other.size]) {
        std::copy(other.data, other.data + size, data);
    }

    // Copy assignment
    Buffer& operator=(const Buffer& other) {
        if (this == &other) return *this;
        delete[] data;
        size = other.size;
        data = new int[size];
        std::copy(other.data, other.data + size, data);
        return *this;
    }

    // Move constructor
    Buffer(Buffer&& other)
        : size(other.size), data(other.data) {
        other.data = nullptr;
        other.size = 0;
    }

    // Move assignment
    Buffer& operator=(Buffer&& other) {
        if (this == &other) return *this;
        delete[] data;
        data = other.data;
        size = other.size;
        other.data = nullptr;
        other.size = 0;
        return *this;
    }
};
```

For the **Move Assignment** we use the [[Move Semantics|std::move()]], I have to use it in dynamic arrays (not needed but we create the copy and `nullptr` the old one) or STL containers like `std::vector` or `std::string` (`v(std::move(other.v))`)

---

## How the compiler picks which one to call

```cpp
Buffer a(5);

Buffer b = a;             // copy constructor — a is an lvalue
Buffer c = std::move(a);  // move constructor — explicitly cast to rvalue
Buffer d = createBuffer();// move constructor — createBuffer() returns a temporary
b = createBuffer();       // move assignment  — b exists, rvalue on the right
b = a;                    // copy assignment  — b exists, lvalue on the right
```

---

## Why nullifying the source is critical
The destructor runs on the moved-from object when it goes out of scope:

```cpp
Buffer(Buffer&& other) : data(other.data), size(other.size) {
    // if we forget this:
    // other.data = nullptr;
}
// when other is destroyed, ~Buffer() calls delete[] data
// but WE are now using that same pointer → double delete 💥
```

Setting `other.data = nullptr` makes `delete[] nullptr` safe — it's a no-op in C++.

---

> [!warning] Common mistakes
> Forgetting `&&` is still an lvalue inside the function:
> 
> ```cpp
> Buffer(Buffer&& other) {
>     data = other.data;    // fine — other.data is just a member access
>     // but if you passed 'other' to another function:
>     someFunction(other);  // ❌ calls COPY, not move — other has a name!
>     someFunction(std::move(other));  // ✅ correct
> }
> ```
