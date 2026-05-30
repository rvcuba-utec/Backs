#programming #genericProgramming 

## Definition
Is a constraint that defines what operations a template parameter must support

### Utility
If I pass an unsupported type to a [[Template Functions|template function]] the compiler throws a massive cryptic error, so to avoid it we can use concepts to restrain it

```c++
template<typename T>
T add(T a, T b) {return a + b;}

int main() {
	add("Hello", "World") // Will throw a cryptic error
	return 0;
}
```

To avoid it we can use `concept` and `requires(){}`. Also requires things like `std::same_as<T>` (for return exactly T) and `std::convertible_to<T>` (for a more flexible option)

```c++
template <typename T>
concept Addable = requires(T a, T b) {
	{a + b} -> std::same_as<T>
};

template <typename T>
T add(T a, T b) {return a + b;}

int main() {
	add("Hello", "World") // Clean compile error
	return 0;
}
```

### Built-in concepts
- `std::integral` → `int`, `long`, `char`, etc.
- `std::floating_point` → `float`, `double`, `long double`
- `std::copyable`, `std::movable`, `std::default_initializable`

Those could be implemented for example

```c++
template<std::integral T>
T factorial(T n) {
	T result = 1;
	for (T i = 2; i <= n; ++i) result *= i;
	return result;
}
```

### Defining certain types
If i want specific values in a template concept i can:

```c++
template<typename T>
concept Required = std::is_same_v<T, int> || std::is_same_v<T, char>
```

this could also be combined with a requires

```c++
template<typename T>
concept Required = std::is_same_v<T, std::string> || requires(T a) {  
	{ a.size() } -> std::convertible_to<std::size_t>
};
```