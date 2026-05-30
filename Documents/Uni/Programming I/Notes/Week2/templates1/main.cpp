#include <concepts>

// Use the abbreviated syntax to test
auto myMax(auto a, auto b) requires std::totally_ordered_with<decltype(a), decltype(b)> {
    return (a > b) ? a : b;
}
