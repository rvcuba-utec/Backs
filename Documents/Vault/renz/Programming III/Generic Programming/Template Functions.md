#programming #genericProgramming
## Definition
Is a special kind of function that acts as a mold, you create a **placeholder** instead of a normal data type.

```c++
template<typename T>
bool compare(T x, T y) {
	return x < y;
}
```

### Different types of placeholders
Its not obligatory to use just one placeholder, but if you use one it is necessary to input only one variable type

```c++
template<typename T1, T2>
bool compare(T1 x, T2 y) {
	return x < y
}
```

This way we can for example compare `int` and `double`.