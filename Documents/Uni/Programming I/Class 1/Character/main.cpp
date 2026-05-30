#include <cstdlib>
#include <ctime>
#include <iostream>
#include <string>
#include <vector>

class Character {
    std::string name;
    int level, health;
    std::vector<int> history;
    std::vector<Character> clan;

    public:
    Character(std::string _name, int _level, int _health): name(_name), level(_level), health(_health) {}
    Character(const Character& other, std::string _name): name(_name), level(other.level), health(other.health), history(other.history) {}

    friend void hist(const Character& obj);

    void explore() {
        int value = rand() % 4 + 1;
        history.push_back(value);
        level += value;
    }

    void recruit(const Character& other) {
        clan.push_back(other);
    }

    void recruit(Character&& other) {
        clan.push_back(std::move(other));
    }

    void info() {
        std::cout << "-------------------------------\n";
        std::cout << "Name   : " << name << std::endl;
        std::cout << "Level  : " << level << std::endl;
        std::cout << "Health : " << health << std::endl;
        std::cout << "History: ";
        hist(*this);

    }
};

void hist(const Character& obj) {
    for (auto i : obj.history) {
        std::cout << "+" << i << ", ";
    }
    std::cout << std::endl;
}

int main() {
    std::srand(std::time(nullptr));

    Character p1("juan", 1, 4);
    p1.explore();
    p1.explore();

    Character p2(p1, "pedro");
    p2.explore();

    p1.info();
    p2.info();
    return 0;
}
