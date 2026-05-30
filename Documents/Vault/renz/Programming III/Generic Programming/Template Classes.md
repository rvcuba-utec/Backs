#programming #genericProgramming
## Definition
#programming
Same as with [[Template Functions]] we can use generic programming to make a class able to receive any type, instead of overloading it.

```c++
template <typename T>
class Pair {
	T a, b;
	
	public:
	Pair(T _a, T _b): a(_a), b(_b)
	T Max();
}
```

When you add a method and **you define it outside the class** and have to re-do the the `template <typename T>` 

```c++
template <typename T>
Pair::Max() {
	return a < b ? b : a;
}
```

## When to use <>

### When yes (must)
1. **Outside the class** (creating objects, passing types, scope resolution):
   ```cpp
   MyClass<int> obj;          // Correct
   void process(MyClass<T> c) // Correct in template context
   template<typename T>
   void MyClass<T>::method()  // Correct: specifies which instantiation
   ```

### When no (no must)
1. **Inside the class body** (Injected Class Name rule):
   C++ automatically injects the template name into the class scope. Inside `template<typename T> class MyClass { ... }`, writing `MyClass` is **exactly equivalent** to `MyClass<T>`.
   ```cpp
   template<typename T>
   class MyClass {
       MyClass* next;      // Automatically means MyClass<T>*
       MyClass(T val) {}   // Constructor
       void copy(const MyClass& other) {} // Parameter type is MyClass<T>
   };
   ```

2. **In [[Friend Functions (Templates)]] declarations inside the class** (when referring to the same template):
   ```cpp
   friend class MyClass;   // Makes all MyClass<U> friends of MyClass<T>
   ```

### When omitting <> is **WRONG**:
```cpp
MyClass obj;              // ERROR: "MyClass is a template, not a type"
void MyClass::method()    // ERROR: Compiler looks for non-template MyClass
MyClass<int> obj2 = obj;  // ERROR: Cannot assign template to non-template
```

## Quick Decision: When to use <> on class names?
| Context | Use `MyClass` or `MyClass<T>`? | Why? |
|---------|-------------------------------|------|
| Inside the class `{ ... }` | `MyClass` (omit `<T>`) | Injected class name handles it automatically |
| Outside class / `main()` | `MyClass<int>` (specify `<T>`) | Compiler needs the exact type to allocate memory |
| Defining methods outside | `template<typename T> void MyClass<T>::foo()` | Scope resolution requires explicit instantiation |
| Referring to a different instantiation | `friend class MyClass;` or `MyClass<U>` | You're talking about another template version |


