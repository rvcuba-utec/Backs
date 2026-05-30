#include <string>
#include <iostream>
#include <concepts>

// Concept created that only takes objects of type "Objetc"
template<typename T>
concept isObject = std::is_same_v<T, Object>;

class Object {
    protected:
    std::string name;

    public:
    friend class Player;

    Object(std::string _name) : name(_name) {}
    virtual void use() = 0;
};

class Weapon : public Object {
    protected:
    int damage;

    public:
    friend class Player;

    Weapon(std::string _name, int _damage) : Object(_name), damage(_damage) {}
    void use() {
        std::cout << "Weapon used dealing " << damage << " points of damage" << std::endl;
    }
};

class Food : public Object {
    protected:
    int health;

    public:
    Food(std::string _name, int _health) : Object(_name), health(_health) {}
    void use() {
        std::cout << "Food used healing " << health << " points of health" << std::endl;
    }
};

class Buffs : public Object {
    protected:
    double damagebuff;

    public:
    Buffs(std::string _name, int _damagebuff) : Object(_name), damagebuff(_damagebuff) {}
    void use() {
        std::cout << "Buff (" << name << ") used adding a " << damagebuff << " points of damage for the next attack" << std::endl;
    }
};

class Player {
    protected:
    std::string name;
    int health;
    int inventorySize;
    Object** inventory;

    public:
    Player(std::string _name, int _health, int _inventorySize) : name(_name), health(_health), inventorySize(_inventorySize), inventory(new Object*[_inventorySize]) {}
    
    ~Player() {
        for (int i = 0; i < inventorySize; i++) {
            delete inventory[i];
        }
        delete[] inventory;
    }

    void addItem(Object* item) {
        for (int i = 0; i < inventorySize; i++) {
            if (inventory[i] == nullptr) {
                inventory[i] = item;
                break;
            }
        }
    }

    void useItem(int index) {
        if (index >= 0 && index < inventorySize && inventory[index] != nullptr) {
            inventory[index]->use();
            delete inventory[index];
            inventory[index] = nullptr;
        }
    }

    //Variadic function
    template<typename... Args>
    void collectItems(Args... args) {
        (addItem(args), ...);
    }

    // Battles with another player
    void combat(Player& other, void (*f)(Player&, Player&)) {
        f(*this, other);
    }

    void attack(Player& other) {
        std::cout << "Choose an item to attack " << other.name << ": " << std::endl;
        for (int i = 0; i < inventorySize; i++) {
            if (inventory[i] != nullptr) {
                std::cout << "[" << i << "] " << inventory[i]->name << std::endl;
            }
        }
        int option;

        std::cout << "Option: ";
        std::cin >> option;
        inventory[option]->use();

        other.health -= inventory[option]->damage;
        std::cout << "Health of " << other.name << ": " << other.health << std::endl;
        std::cout << std::endl;
    }
};

void magicCombat(Player& p1, Player& p2) {
    std::cout << "Magic combat" << std::endl;
    p1.attack(p2);
    p2.attack(p1);
}

int main() {
    Player p1("Player 1", 100, 5);
    p1.collectItems(new Weapon("Sword", 10), new Food("Apple", 20));
    p1.useItem(0);
    p1.useItem(1);
    return 0;
}