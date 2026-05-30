The core idea is simple: **if the source is a temporary that's about to die, why copy its data? Just steal it.**

## The problem first

```cpp
Buffer createBuffer() {
    Buffer temp(1000000);   // allocate 1 million ints
    return temp;            // temp is about to die...
}

Buffer b = createBuffer();  // ...but we COPY all 1 million ints first
                            // then destroy the original
```

That's a massive, pointless copy. We allocated, copied, then immediately threw away the original.

---

## The move idea
Instead of copying the data, just **steal the pointer** and **leave the source empty**:

```cpp
// COPY: expensive — allocates new memory and duplicates everything
Buffer a(5);
Buffer b = a;  // b gets its own separate array

// MOVE: cheap — just steals the pointer
Buffer c = std::move(a);  // c takes a's pointer, a is left empty

//c is now the new owner of the data
```

Visually:
```
// After COPY:
a.data → [1, 2, 3, 4, 5]
b.data → [1, 2, 3, 4, 5]   ← separate allocation

// After MOVE:
a.data → nullptr           ← left empty ("moved-from" state)
c.data → [1, 2, 3, 4, 5]   ← same allocation, just stolen
````

No new allocation. No copying. Just pointer reassignment.

---

## What is `std::move`?
Here's a common misconception — **`std::move` doesn't actually move anything.**

It just **casts an lvalue to an rvalue reference**, telling the compiler _"treat this as a temporary, it's okay to steal from it"_:

```cpp
Buffer a(5);
Buffer c = std::move(a);  // std::move just says "a is fair game"
//                            the actual stealing happens in the move constructor
```

After this, `a` is in a **valid but unspecified state** — you shouldn't use it unless you reassign it first.

---

### When does the compiler move automatically?
You don't always need `std::move` explicitly. The compiler moves automatically when the source is already an rvalue:

```cpp
Buffer b = createBuffer();  // compiler moves automatically — no std::move needed
//         ^^^^^^^^^^^^^^
//         this returns a temporary (rvalue)
```

You only need `std::move` explicitly when you want to move from an **lvalue** — something that has a name:

```cpp
Buffer a(5);
Buffer b = a;             // copies — a is an lvalue
Buffer c = std::move(a);  // moves — you explicitly said "treat a as temporary"
```

---

> [!warning] Common mistakes
> 1. Using an object after moving from it:
> 
> ```cpp
> Buffer a(5);
> Buffer b = std::move(a);
> a.data[0] = 1;  // a.data is nullptr now — undefined behavior
> ```
> 
> 2. Thinking `std::move` is free performance:
> 
> ```cpp
> return std::move(localVar);  // ❌ actually PREVENTS compiler optimization
>                              // just write: return localVar;
> ```
> 
> The compiler is often smarter than you here — let it do its thing.
> 
> 3. If you want to `std::move` something, it **cannot be const** — move requires the ability to modify (and empty) the source. 
