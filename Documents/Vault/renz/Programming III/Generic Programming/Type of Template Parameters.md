#programming #genericProgramming
## Type Parameters
The normal type of parameter `<T>` for example. Used in [[Template Functions]] and [[Template Classes]]

- Can have **defaults**: `template<typename T = int>`
- Can be **variadic** (parameter packs): `template<typename... Args>`

```cpp
template<typename T>
T square(T a) {
    T r = a * a; // 'r' automatically gets the exact type of 'a'
    return r;
}
// Usage:
square(5);    // T = int
square(2.5);  // T = double
```

## Non-Type Parameters
Placeholders for actual **values**, not types. These must be **compile-time constants**.

- **Allowed Types:** Integers, `char`, `bool`, pointers, references, and `auto`
 - **Syntax:** `template<int N>`, `template<double Val>`, `template<auto K>`

### Features
Can also have defaults: `template<int Size = 10>`

```cpp
template<int Power, int Offset>
double sum_pow(int a, int b) {
    return std::pow(a + b, Power) + Offset;
}
// Usage:
sum_pow<3, 5>(2, 3); // Power=3, Offset=0.5 → (2+3)^3 + 0.5 ≈ 125
```

### When to use
It's not that common

---

## Template Template Parameters
### What it is
A placeholder for **another template itself** (usually a container like `std::vector` or `std::list`).
- **Syntax:** `template<template<typename> class Container, typename T>`
- It helps when for example using a vector but don't want to be limited in what type of elements it might have

```cpp
// Accepts any 1-parameter template (vector, list, deque, etc.)
template<template<typename> class C, typename T>
void print(const C<T>& cont) {
    for (const auto& elem : cont)
        std::cout << elem << " ";
    std::cout << "\n";
}

// Usage:
std::vector<int> v = {3, 2, 7};
std::list<char> l = {'a', 'b', 'c'};
print(v); // C = std::vector, T = int
print(l); // C = std::list,   T = char
```
*(Note: Modern C++ often simplifies this with `template<typename C>` and deduction, but the template-template syntax remains fundamental for advanced library design.)*

---

**Key Takeaway:** Template parameters aren't just for types. You can pass:
1. **Types** (`typename T`) → for flexible data handling
2. **Values** (`int N`, `auto K`) → for compile-time configuration
3. **Templates** (`template<typename> class C`) → for generic container abstractions
