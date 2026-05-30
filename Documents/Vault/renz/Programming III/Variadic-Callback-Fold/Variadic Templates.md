#programming #genericProgramming

## Definition
It's basically a template that can accept multiple arguments, so it helps to not [[Overloading Templates|overload templates]] multiple times.

```cpp
template<typename... Ts>
void Foo(Ts... args) {...}
```

- You can find how many arguments were given using: `sizeof...(args)`
- You cannot iterate trough them using loops

## Alias Templates
Creates an **alias** for a template family, in a specific configuration of parameters

```cpp
template<typename T, typename... Ts>
void foo(T a, Ts... args) {...}
```

If i always need the `int` version of the first parameter, i can use:

```cpp
template<typename... Ts>
using intFoo = foo<int, Ts...>
```

so later i could type just the variadic args

```cpp
intFoo("Juan", "Pedro");
```