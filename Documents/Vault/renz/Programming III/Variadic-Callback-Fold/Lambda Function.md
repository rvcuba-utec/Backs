#programming 

## Definition
Is an  inline function, defined exactly where necessary.

### Syntax
```cpp
[capture](parameters) mutable noexcept -> return_type { body }
```

| Part | What it does |
|:---|:---|
| `[capture]` | **Crucial!** Specifies which outside variables the lambda can "see" and how (by value or reference). |
| `(parameters)` | Optional list of input arguments, just like a normal function. |
| `mutable` | Optional. Allows you to **modify** variables that were captured *by value*. |
| `noexcept` | Optional. Tells the compiler the lambda won't throw exceptions. |
| `-> type` | Optional return type. If omitted, C++ usually deduces it automatically. |
| `{ body }` | The actual code that runs when you call the lambda. |

#### Capture Clause `[capture]`
This is what makes lambdas powerful. It decides what external variables the lambda can access:
- `[]` → Captures **nothing**. Cannot use any outside variables.
- `[=]` → Captures **all** used outside variables **by value** (makes copies).
- `[&]` → Captures **all** used outside variables **by reference** (modifies originals).
- `[var1, &var2]` → Captures specific variables: `var1` by value, `var2` by reference.

**Simple Example:**
```cpp
int base = 10;
int multiplier = 3;

// Captures 'base' by value, 'multiplier' by reference
auto calc = [base, &multiplier](int x) {
    multiplier = 5; // OK! modifier because captured by ref
    return x * base;
};

std::cout << calc(2) << "\n"; // Prints 20 (2 * 10)
std::cout << multiplier << "\n"; // Prints 5 (was modified inside lambda)
```

## Extras
- It always has to return auto
- `[&]` it's not the same as `mutable`, since `mutable` never changes the variables outside the scope of the lambda