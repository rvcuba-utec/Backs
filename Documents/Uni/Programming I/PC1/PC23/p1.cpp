#include <iostream>
#include <string>

//concept
template <typename T>
concept Numeric = requires(T a, T b) {
    { a + b } -> std::same_as<T>;
    { a * b } -> std::same_as<T>;
};

struct Stats {
    float hp, atk, def;

    Stats operator+(const Stats& other) const {
        return {hp + other.hp, atk + other.atk, def + other.def};
    }

    Stats operator*(float mult) const {
        return {hp * mult, atk * mult, def * mult};
    }
};

//variadic y template y class template
template <typename... Args>
class Signal {
    using Handler = void (*)(Args...);
    Handler handlers[5];
    int size = 0;

public:
    void subscribe(Handler h) {
        if (size < 5) handlers[size++] = h;
    }

    void fire(Args... args) {
        for (int i = 0; i < size; ++i) handlers[i](args...);
    }
};

class Entity {
    std::string name;
    Stats* stats;

public:
    Entity(std::string n, Stats s) : name(n) {
        stats = new Stats(s);
    }

    Entity(const Entity& other) : name(other.name + " (Copy)") {
        stats = new Stats(*other.stats);
    }

    Entity& operator=(const Entity& other) {
        if (this != &other) {
            delete stats;
            name = other.name;
            stats = new Stats(*other.stats);
        }
        return *this;
    }

    ~Entity() {
        delete stats;
    }

    void applyDamage(float dmg) {
        float reduction = stats->def * 0.1f;
        stats->hp -= (dmg - reduction);
        std::cout << name << " HP actual: " << stats->hp << "\n";
    }

    Stats& getStats() {return *stats;}
    std::string getName() {return name;}
};

class AbilityBase {
public:
    virtual ~AbilityBase() {}
    virtual void execute(Entity& c, Entity& t) = 0;
};

template <typename F>
class Action : public AbilityBase {
    F effect;
public:
    Action(F f) : effect(f) {}
    void execute(Entity& c, Entity& t) override {
        effect(c, t);
    }
};

void onHit(std::string name) {
    std::cout << "EVENTO: " << name << " fue atacado\n";
}

int main() {
    Entity* p1 = new Entity("p1", {100, 2, 100});
    Entity* malo = new Entity("Malo", {40, 5, 100});

    Signal<std::string> combatSignal;
    combatSignal.subscribe(onHit);

    float damage = 1.5f; 

    //lambda
    auto efecto = [damage, &combatSignal](Entity& magician, Entity& target) {
        Stats bonus = {0, 1, 0};
        Stats finalStats = (magician.getStats() + bonus) * damage;
        
        target.applyDamage(finalStats.atk);
        combatSignal.fire(target.getName());
    };

    AbilityBase* specialAttack = new Action(efecto);

    specialAttack->execute(*p1, *malo);
    
    std::cout << "\nStats de " << p1->getName() << "\n";
    std::cout << "HP: " << p1->getStats().hp << "\n";
    std::cout << "Ataque: " << p1->getStats().atk << "\n";
    std::cout << "Defensa: " << p1->getStats().def << "\n";

    return 0;
}