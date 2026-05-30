#programming #genericProgramming 

## Definition
Let's me combine all the arguments of a parameter pack of a [[Variadic Templates]] using binary operators like +, -, /, ...

### Syntax
| Pattern                 | Expansion                                    | Meaning     |
| ----------------------- | -------------------------------------------- | ----------- |
| `(pack op ...)`         | `(a1 op (a2 op (a3 op (... op an))))`        | Right Unary |
| `(... op pack)`         | `(((( a1 op ...) op an-2) op an-1)) op an`   | Left Unary  |
| `(pack op ... op init)` | `(a1 op (a2 op (... an-1 op (an op init))))` |             |
| `(init op ... op pack)` | `(((init op a1) op a2) ... op an)`           |             |
### Tricks
#### Indexes on fold expressions
`std::index_sequence_for<Ts...>` is a helper alias template introduced in **C++14**. It is used to generate a compile-time sequence of increasing integers (0, 1, 2, ...) corresponding to the number of types in a variadic parameter pack. 

```
template< class... Ts >
using index_sequence_for = std::make_index_sequence<sizeof...(Ts)>;
```

Essentially, if you have a pack of types `int, float, char`, calling `std::index_sequence_for<int, float, char>` is equivalent to calling `std::index_sequence<0, 1, 2>`.