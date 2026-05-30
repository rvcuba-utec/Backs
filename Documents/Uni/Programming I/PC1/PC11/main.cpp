#include <iostream>

class Item {
    protected:
    std::string name;
    
    public:
    friend class Player;
    Item(std::string _name) : name(_name) {}
    virtual void use() = 0;
};

class Weapon : public Item {
    friend class Player;
    protected:
    int damage;
    
    public:
    Weapon(std::string _name, int _damage) : Item(_name), damage(_damage) {}
};

class Axe : public Weapon {
    public:
    Axe() : Weapon("Axe", 5) {}
    void use() override {std::cout << "Axe used dealing " << damage << " points of damage" << std::endl;}
};

class Sword : public Weapon {
    protected:
    double weight;
    public:
    Sword(double _weight) : Weapon("Sword", 10), weight(_weight) {}
    void use() override {std::cout << "Sword used dealing " << damage*weight << " points of damage" << std::endl;}
};

class Bow : public Weapon {
    protected:
    int precision;
    public:
    Bow(int _precision) : Weapon("Bow", 15), precision(_precision) {}
    void use() override {std::cout << "Bow used dealing " << damage*precision << " points of damage" << std::endl;}
};

class Staff : public Weapon {
    protected:
    int magic;
    public:
    Staff(int _magic) : Weapon("Staff", 20), magic(_magic) {}
    void use() override {std::cout << "Staff used dealing " << damage + magic << " points of damage" << std::endl;}
};

class Player {
    protected:
    std::string name;
    Weapon** weapons;
    int sizeInventory;
    int numWeapons;
    int health;
    
    public:
    Player(std::string _name, int _sizeInventory, int _health) : name(_name), sizeInventory(_sizeInventory), weapons(new Weapon*[sizeInventory]), numWeapons(0), health(_health) {}
    ~Player() {
        for (int i = 0; i < numWeapons; i++) {
            delete weapons[i];
        }
        delete[] weapons;
    }

    void addWeapon(Weapon* weapon) {
        if (numWeapons < sizeInventory) {
            weapons[numWeapons] = weapon;
            numWeapons++;
        }
    }

    void attack(Player& other) {
        std::cout << "Choose a weapon to attack " << other.name << ": " << std::endl;
        for (int i = 0; i < numWeapons; i++) {
            std::cout << "[" << i << "] " << weapons[i]->name << std::endl;
        }
        int option;

        std::cout << "Option: ";
        std::cin >> option;
        weapons[option]->use();

        other.health -= weapons[option]->damage;
        std::cout << "Health of " << other.name << ": " << other.health << std::endl;
        std::cout << std::endl;
    }

    template<typename... Ts>
    void collectWeapons(Ts... args) {
        (addWeapon(args), ...);
    }

    void combat(Player& other, void (*f)(Player&, Player&)) {
        f(*this, other);
    }
};

// Example function to try the callback
void magicCombat(Player& p1, Player& p2) {
    std::cout << "Magic combat" << std::endl;
    p1.attack(p2);
    p2.attack(p1);
}



int main() {
    Player p1("Player 1", 4, 100);
    Player p2("Player 2", 3, 100);

    p1.addWeapon(new Axe());
    p2.addWeapon(new Sword(0.5));

    p1.collectWeapons(new Bow(2), new Staff(10));

    p1.attack(p2);
    p2.attack(p1);
    
    p1.combat(p2, magicCombat);

    return 0;
}