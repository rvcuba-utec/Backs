The core question is: **does this expression have a persistent memory address?**
## l-values
It has as an address, can appear on the _left_ of `=`

```cpp
int x = 10;   // x is an lvalue — it lives in memory, you can take &x
x = 20;       // valid: x has an address to write to
```

## r-value
It is a temporary, no persistent address, can only appear on the _right_ of `=`

```cpp
int y = x + 5;  // (x + 5) is an rvalue — it's a temporary result, gone after this line
// x + 5 = 20;  // ❌ ERROR: can't assign to a temporary
```

## Simple test
A simple mental test: _can you take its address with `&`?_

```cpp
int x = 10;
int* p1 = &x;        // ✅ lvalue — has an address
// int* p2 = &(x+5); // ❌ rvalue — no address to take
```

> [!warning] Common mistake
> Thinking "lvalue = left side, rvalue = right side" too literally.
> ```cpp
> int x = 10;
> int y = x;  // x is on the RIGHT, but it's still an lvalue!
> ```

> [!tip] The only exception are string
> String literals are stored in a fixed, read-only section of memory for the entire lifetime of the program.
> Since they have a persistent address, they qualify as lvalues:
> ```cpp
> const char* p = &("hello"[0]);  // ✅ you CAN take its address
> ```
