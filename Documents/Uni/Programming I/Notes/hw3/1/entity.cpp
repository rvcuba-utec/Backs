#include "entity.h"

Entity::Entity(std::string n, int lvl, double hp, int px, int py)
    : name(std::move(n)), level(std::max(1, lvl)), health(std::max(0.0, hp)), x(px), y(py) {}
std::string Entity::getName() const { return name; }
int Entity::getLevel() const { return level; }
double Entity::getHealth() const { return health; }
int Entity::getX() const { return x; }
int Entity::getY() const { return y; }
void Entity::setName(const std::string& n) { name = n; }
void Entity::setLevel(int l) { level = std::max(1, l); }
void Entity::setHealth(double h) { health = std::max(0.0, h); }
void Entity::setPosition(int px, int py) { x = px; y = py; }
std::string Entity::getStateSnapshot() const {
    std::ostringstream oss;
    oss << "Name:" << name << " | Lvl:" << level
        << " | HP:" << std::fixed << std::setprecision(1) << health
        << " | Pos:(" << x << "," << y << ")";
    return oss.str();
}
