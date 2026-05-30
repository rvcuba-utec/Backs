```cpp
std::copy(first, last, destination);
```

It just copies elements from a range `[first, last)` into `destination`. That's it.
So in our case:

```cpp
std::copy(other.data, other.data + size, data);
//        ^start      ^end (exclusive)   ^where to copy into
```

Since `data` is a pointer to an array, `other.data + size` is just pointer arithmetic for "one past the last element" — the standard way to express a range in C++.
It's essentially equivalent to:

```cpp
for (int i = 0; i < size; i++)
    data[i] = other.data[i];
```

> [!danger] Where it gets tricky
> If someone stores a matrix as a **pointer to pointers** (`int**`):
> 
> ```cpp
> int** data;  // each row is a separate heap allocation
> ```
> 
> Then `std::copy` on `data` would shallow-copy the row pointers — same problem as before. You'd need to copy each row individually:
> 
> ```cpp
> data = new int*[rows];
> for (int i = 0; i < rows; i++) {
>     data[i] = new int[cols];
>     std::copy(other.data[i], other.data[i] + cols, data[i]);
> }
> ```
