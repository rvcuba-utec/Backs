#include <iostream>
#include <string>
#include <vector>

template<typename T>
T Max(std::vector<T> vec) {
    T a = vec[0];
    for (size_t i = 1; i < vec.size(); i++) if (a < vec[i]) a = vec[i];
    return a;
}

template<>
std::string Max<std::string>(std::vector<std::string> vec) {
    std::string a = vec[0];
    auto countVocals = [](std::string text) {
        int count = 0;
        for (int i = 0; i < text.size(); i++) if (text[i] == 'a' || text[i] == 'e' || text[i] == 'i' || text[i] == 'o' || text[i] == 'u') count++;
        return count;
    };
    for (size_t i = 1; i < vec.size(); i++) if (countVocals(a) < countVocals(vec[i])) a = vec[i];
    return a;
}

int main() {
    std::vector<int> v = {1,2,3};
    std::vector<std::string> a = {"aaaaa", "c++", "juanpedro"};
    std::cout << Max(a) << std::endl;
}
