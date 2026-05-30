#ifndef COMMAND_CENTER_H
#define COMMAND_CENTER_H
#include <iostream>
#include <string>
#include <list>
#include <map>
#include <functional>
#include <utility>
#include "entity.h"

using Command = std::function<void(const std::list<std::string>&)>;
using MacroSteps = std::list<std::pair<std::string, std::list<std::string>>>;

void cmd_move_free(Entity& ent, const std::list<std::string>& args);
void cmd_set_level_free(Entity& ent, const std::list<std::string>& args);
void cmd_set_name_free(Entity& ent, const std::list<std::string>& args);

struct DamageCommand {
    Entity& entity;
    int executionCount = 0;
    explicit DamageCommand(Entity& e) : entity(e) {}
    void operator()(const std::list<std::string>& args);
};

struct BuffCommand {
    Entity& entity;
    int useCount = 0;
    explicit BuffCommand(Entity& e) : entity(e) {}
    void operator()(const std::list<std::string>& args);
};

struct LogCommand {
    Entity& entity;
    int logCount = 0;
    explicit LogCommand(Entity& e) : entity(e) {}
    void operator()(const std::list<std::string>& args);
};

class CommandCenter {
private:
    std::map<std::string, Command> commands;
    std::map<std::string, MacroSteps> macros;
    std::list<std::string> history;
    Entity* entity;
public:
    explicit CommandCenter(Entity& ent);
    void registerCommand(const std::string& name, Command cmd);
    void removeCommand(const std::string& name);
    void execute(const std::string& name, const std::list<std::string>& args);
    void registerMacro(const std::string& name, const MacroSteps& steps);
    void executeMacro(const std::string& name);
    void printHistory() const;
};
#endif
