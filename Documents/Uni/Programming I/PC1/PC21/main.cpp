#include <iostream>
#include <vector>
#include <string>

class Combatant {
public:
    virtual ~Combatant() = default;
    virtual void takeDamage(int damage) = 0;
    virtual void applyBuff(int buff) = 0;
};

template<typename T>
class Stats {
public:
    T value;

    Stats(int v) : value(v) {}

    int getValue() const { return value; }

    void setValue(int v) { value = v; }
};


class Player : public Combatant {
private:
    std::string name;
    Stats<int> health;

public:
    Player(std::string _name, int _health) : name(_name), health(_health) {}

    void takeDamage(int damage) {
        int currentHealth = health.getValue();
        currentHealth -= damage;
        if (currentHealth < 0) {
            currentHealth = 0;
        }
        health.setValue(currentHealth);
        std::cout << "Health: " << health.getValue() << std::endl;
    }

    void applyBuff(int buff) {
        int currentHealth = health.getValue();
        currentHealth += buff;
        if (currentHealth < 0) {
            currentHealth = 0;
        }
        health.setValue(currentHealth);
        std::cout << "Health: " << health.getValue() << std::endl;
    }
};

class EventDispatcher {
private:
    std::vector<void(*)(Player*)> events;

public:
    // Method to register an event
    void registerEvent(void(*event)(Player*)) {
        events.push_back(event);
    }

    // Method to trigger all registered events
    void triggerEvents(Player* player) {
        for (auto& event : events) {
            event(player);
        }
    }
};

// Example usage of the classes
void attack(Player* attacker, Player* defender, int damage) {
    defender->takeDamage(damage);
}

int main() {
    Player player("pedro", 100);
    EventDispatcher dispatcher;

    // Registering an event that applies a buff
    dispatcher.registerEvent([](Player* player) { player->applyBuff(20); });

    // Trigger all registered events
    dispatcher.triggerEvents(&player);

    return 0;
}