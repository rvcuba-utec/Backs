A reference is just an **alias** — another name for an existing object. There are two kinds, and they each bind to different things.

## l-value Reference (`&`)
Binds to **lvalues** — things with a persistent address.

```cpp
int x = 10;
int& ref = x;   // ref is an alias for x
ref = 20;       // same as writing x = 20
std::cout << x; // prints 20
```

```cpp
int& bad = 5;   // ❌ ERROR: can't bind lvalue reference to a temporary
```

## r-value Reference (`&&`)
Binds to **rvalues** — temporaries.

```cpp
int&& rref = 5;      // ✅ binds to the temporary value 5
int&& rref2 = x + 1; // ✅ binds to the temporary result of x+1
int&& bad = x;       // ❌ ERROR: x is an lvalue, not a temporary
```

>[!tip] One exception "const&"
>A `const` lvalue reference can bind to _both_ lvalues and rvalues:
>```cpp
>const int& ref1 = x;  // ✅ lvalue
>const int& ref2 = 5;  // ✅ rvalue too — lifetime of temporary is extended
>```

This is why functions like `void print(const std::string& s)` can accept both variables _and_ temporary strings.

## Why does this matter in functions?
This is where it clicks. You can write different overloads for lvalues and rvalues:

```cpp
void process(int& x)  { std::cout << "lvalue\n"; }
void process(int&& x) { std::cout << "rvalue\n"; }

int a = 10;
process(a);       // prints "lvalue"
process(42);      // prints "rvalue"
process(a + 1);   // prints "rvalue"
```

The compiler automatically picks the right overload — this is the foundation of how **move semantics** work.

>[!warning] Common confusion
>Once you name an rvalue reference, it _becomes_ an lvalue inside the function:
>```cpp
>void process(int&& x) {
  >  // x has a name here, so x itself is an lvalue inside this scope!
  >  int& ref = x;  // ✅ valid
>}
>```
>
> Normally, binding a temporary to a `&` reference is dangerous:
> 
> ```cpp
> int& ref = 5;  // ❌ ERROR
> // if this were allowed, you could do:
> ref = 10;      // modifying a temporary? nonsense — it's already gone
> ```
> 
> The compiler blocks it to protect you from modifying something that doesn't persist.
> But with `const`:
> 
> ```cpp
> const int& ref = 5;  // ✅ OK
> ```
> 
> There's no danger anymore — **you're promising not to modify it**. Since you can't write `ref = 10`, there's no risk. The compiler rewards that promise by allowing the binding, and as a bonus it **extends the temporary's lifetime** to match the reference.

## The lvalue reference creates an rvalue
This surprises a lot of people. The `&&` in the parameter means "I was _called with_ an rvalue", not "I _am_ an rvalue".