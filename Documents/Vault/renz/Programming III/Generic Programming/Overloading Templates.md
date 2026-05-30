#programming #genericProgramming 

## Overloading
When we define a [[Template Functions| template function]] with different set of parameters.

```c++
template<typename T>
T Max(T a, T b) {
	return (a > b) ? a:b;
}

template<typename T>
T Max(T a, T b, T c) {
	return Max(a, Max(b, c));
}
```
