#include "command_center.h"
#include <stdexcept>
#include <algorithm>

void cmd_move_free(Entity& ent, const std::list<std::string>& args) {
    if (args.size() != 2) { std::cout << "[ERROR] move requires exactly 2 arguments.\n"; return; }
    try {
        int nx = std::stoi(args.front());
        int ny = std::stoi(args.back());
        ent.setPosition(nx, ny);
    } catch (const std::exception& e) {
        std::cout << "[ERROR] Invalid numeric values for move: " << e.what() << "\n";
    }
}

void cmd_set_level_free(Entity& ent, const std::list<std::string>& args) {
    if (args.size() != 1) { std::cout << "[ERROR] set_level requires 1 argument.\n"; return; }
    try {
        int nl = std::stoi(args.front());
        if (nl < 1) throw std::invalid_argument("Level must be >= 1");
        ent.setLevel(nl);
    } catch (const std::exception& e) {
        std::cout << "[ERROR] Invalid level: " << e.what() << "\n";
    }
}

void cmd_set_name_free(Entity& ent, const std::list<std::string>& args) {
    if (args.size() != 1) { std::cout << "[ERROR] set_name requires 1 argument.\n"; return; }
    ent.setName(args.front());
}

void DamageCommand::operator()(const std::list<std::string>& args) {
    if (args.size() != 1) { std::cout << "[ERROR] damage requires 1 argument.\n"; return; }
    try {
        double dmg = std::stod(args.front());
        if (dmg < 0) throw std::invalid_argument("Damage must be >= 0");
        entity.setHealth(entity.getHealth() - dmg);
        ++executionCount;
    } catch (const std::exception& e) {
        std::cout << "[ERROR] Invalid damage value: " << e.what() << "\n";
    }
}

void BuffCommand::operator()(const std::list<std::string>& args) {
    if (args.size() != 1) { std::cout << "[ERROR] buff requires 1 argument.\n"; return; }
    try {
        double amt = std::stod(args.front());
        if (amt < 0) throw std::invalid_argument("Buff must be >= 0");
        entity.setHealth(std::min(150.0, entity.getHealth() + amt));
        ++useCount;
    } catch (const std::exception& e) {
        std::cout << "[ERROR] Invalid buff value: " << e.what() << "\n";
    }
}

void LogCommand::operator()(const std::list<std::string>& args) {
    if (!args.empty()) { std::cout << "[LOG] " << args.front() << "\n"; }
    ++logCount;
}

CommandCenter::CommandCenter(Entity& ent) : entity(&ent) {}

void CommandCenter::registerCommand(const std::string& name, Command cmd) {
    commands[name] = std::move(cmd);
}

void CommandCenter::removeCommand(const std::string& name) {
    std::map<std::string, Command>::iterator it = commands.find(name);
    if (it != commands.end()) {
        commands.erase(it);
        std::cout << "[System] Command '" << name << "' removed dynamically.\n";
    } else {
        std::cout << "[System] Cannot remove '" << name << "': not found.\n";
    }
}

void CommandCenter::execute(const std::string& name, const std::list<std::string>& args) {
    std::map<std::string, Command>::iterator it = commands.find(name);
    if (it == commands.end()) {
        history.push_back("Command: " + name + " | ERROR: Not registered");
        std::cout << "[ERROR] Command '" << name << "' not found.\n";
        return;
    }

    std::string before = entity->getStateSnapshot();
    it->second(args);
    std::string after = entity->getStateSnapshot();

    history.push_back("Command: " + name + " | Before: " + before + " | After: " + after);
}

void CommandCenter::registerMacro(const std::string& name, const MacroSteps& steps) {
    macros[name] = steps;
}

void CommandCenter::executeMacro(const std::string& name) {
    std::map<std::string, MacroSteps>::iterator macro_it = macros.find(name);
    if (macro_it == macros.end()) {
        history.push_back("Macro: " + name + " | ERROR: Not registered");
        std::cout << "[ERROR] Macro '" << name << "' not found.\n";
        return;
    }

    const MacroSteps& steps = macro_it->second;
    std::cout << "[Macro] Executing '" << name << "'...\n";

    std::list<std::pair<std::string, std::list<std::string>>>::const_iterator step_it = steps.begin();
    for (; step_it != steps.end(); ++step_it) {
        const std::string& cmdName = step_it->first;
        const std::list<std::string>& cmdArgs = step_it->second;

        std::map<std::string, Command>::iterator cmd_it = commands.find(cmdName);
        if (cmd_it == commands.end()) {
            history.push_back("Macro: " + name + " | HALTED: command '" + cmdName + "' missing");
            std::cout << "[ERROR] Macro halted: command '" << cmdName << "' not found.\n";
            return;
        }
        std::cout << "  -> Executing step: " << cmdName << "\n";
        execute(cmdName, cmdArgs);
    }
    std::cout << "[Macro] '" << name << "' completed successfully.\n";
}

void CommandCenter::printHistory() const {
    std::cout << "\n--- EXECUTION HISTORY ---\n";
    std::list<std::string>::const_iterator hit = history.begin();
    for (; hit != history.end(); ++hit) {
        std::cout << *hit << "\n";
    }
    std::cout << "\n";
}
