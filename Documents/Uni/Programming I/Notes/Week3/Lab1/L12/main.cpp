#include <iostream>
#include <concepts>
#include <type_traits>

template<typename T>
concept Required = std::is_same_v<T, int> || std::is_same_v<T, char> || std::is_same_v<T, float>;

template<Required T>
float add(T a, T b) {
    return static_cast<float>(a + b);
}

int main() {
    std::cout << add(1,2) << std::endl;
    std::cout << add('B','A') << std::endl;
    std::cout << add(3.1f, 5.3f) << std::endl;
    //std::cout << add('B','Ah') << std::endl;

    return 0;
}
