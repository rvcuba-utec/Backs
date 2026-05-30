#programming 

### `std::for_each`
**What it does:** Iterates through a range and applies a callable to every element. Used when you want to perform an action (like printing, logging, or modifying) without writing a manual `for` loop.
**Example (from Slides 70-74):**
```cpp
vector<int> v = {10, 20, 30};
for_each(v.begin(), v.end(), [](int x) { cout << x << " "; });
// Output: 10 20 30
```

### `std::generate`
**What it does:** Fills a range by repeatedly calling a callable that returns the next value. Perfect for initializing containers with sequential, random, or computed data.
**Example (from Slide 71):**
```cpp
vector<int> v(5);
int n = 1;
generate(v.begin(), v.end(), [&n]() { return n++; });
// v becomes: {1, 2, 3, 4, 5}
```

### `std::sort`
**What it does:** Sorts elements in a range. By default it uses `<`, but you can pass a custom callable to define exactly how elements should be ordered.
**Example (from Slide 73):**
```cpp
vector<string> words = {"Hola", "Mundo", "en", "C++"};
sort(words.begin(), words.end(), [](const string& a, const string& b) {
    return a.size() < b.size(); // Sort by string length
});
// Result: "en", "C++", "Hola", "Mundo"
```

### `std::find`
**What it does:** Searches a range for the first element that matches a specific value (or satisfies a condition). Returns an iterator to the found element, or `.end()` if nothing matches.
**Example (Standard C++, fits PDF style):**
```cpp
vector<int> v = {10, 20, 30, 40};
auto it = find(v.begin(), v.end(), 30);
if (it != v.end()) {
    cout << "Found: " << *it << "\n"; // Output: Found: 30
}
```

### `std::transform`
**What it does:** Applies a callable to each element in a source range and writes the transformed result to a destination range. Used for mapping, converting, or calculating new values.
**Example (from Slide 74):**
```cpp
vector<int> v = {1, 2, 3, 4, 5};
// Assuming: int fibonacci(int n) { ... }
transform(v.begin(), v.end(), v.begin(), fibonacci);
// v becomes: {1, 1, 2, 3, 5}
```

### `std::shuffle`
**What it does:** Randomly rearranges the elements in a range using a random number generator. (Replaces the deprecated `random_shuffle`.)
**Example (Standard C++, fits PDF style):**
```cpp
#include <random>
vector<int> v = {1, 2, 3, 4, 5};
random_device rd;
mt19937 gen(rd());
shuffle(v.begin(), v.end(), gen);
// v is now in a random order, e.g., {3, 5, 1, 4, 2}
```

---

**Key Connection to the Lesson:** All six functions **rely on callables** (functions, functors, or lambdas) to define *what happens* to the data. The algorithm handles the looping, bounds, and optimization; you just supply the behavior.
