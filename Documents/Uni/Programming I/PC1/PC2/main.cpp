#include <iostream>
#include <vector>
#include <string>

class Stats {
    friend Player;
    int value;

    public:
    Stats(int initialValue) : value(initialValue) {}
    
    Stats operator+(const Stats& other) const {
        return Stats(value + other.value);
    }

    Stats operator*(int multiplier) const {
        return Stats(value * multiplier);
    }

    int getValue() const {
        return value;
    }
};

class Player {
    std::string name;
    Stats health;

    friend void attack(Player* attacker, Player* defender, int damage);

    public:
    Player(std::string _name, int _health) : name(_name), health(_health) {}

    void takeDamage(int damage) {
        health.value -= damage;
        if (health.value < 0) {
            health.value = 0;
        }
        std::cout << name << " took " << damage << " damage. Health: " << health.value << std::endl;
    }

    void applyBuff(int buff) {
        health.value += buff;
        std::cout << name << " received a buff of " << buff << ". Health: " << health.value << std::endl;
    }
};


class EventDispatcher {
    std::vector<void(Player*)> events;

    public:
    void registerEvent(void(*event)(Player*)) {
        events.push_back(event);
    }

    void dispatchEvent(Player* Player) {
        for (auto event : events) {
            event(Player);
        }
    }
};

void attack(Player* attacker, Player* defender, int damage) {
    std::cout << attacker->name << " attacks " << defender->name << " for " << damage << " damage." << std::endl;
    defender->takeDamage(damage);
}

int main() {
    Player player("Player", 100);
    Player enemy("Enemy", 100);

    EventDispatcher dispatcher;
    dispatcher.registerEvent([](Player* Player) {dynamic_cast<Player*>(Player)->applyBuff(20);});
    dispatcher.registerEvent([&player, &enemy]() {attack(&player, &enemy, 30);});

    dispatcher.dispatchEvent(&player);
    dispatcher.dispatchEvent(&enemy);
    
    return 0;
}