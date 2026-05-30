#ifndef ENTITY_H
#define ENTITY_H
#include <string>
#include <sstream>
#include <iomanip>
#include <algorithm>

class Entity {
private:
    std::string name;
    int level;
    double health;
    int x, y;
public:
    Entity(std::string n, int lvl, double hp, int px, int py);
    std::string getName() const;
    int getLevel() const;
    double getHealth() const;
    int getX() const;
    int getY() const;
    void setName(const std::string& n);
    void setLevel(int l);
    void setHealth(double h);
    void setPosition(int px, int py);
    std::string getStateSnapshot() const;
};
#endif
