#programming #genericProgramming

## Specialization
When the number of parameters remains the same (contrary to [[Overloading Templates]]), but in this case we want to target a specific type

```c++
template<typename T>
void print(T val) {
	std::cout << "Generic: " << val << "\n";
}

template<typename T>
void print<std::string>(const std::string& T) {
	std::cout << "String Specialization: \"" << val << "\"\n";
}
```
