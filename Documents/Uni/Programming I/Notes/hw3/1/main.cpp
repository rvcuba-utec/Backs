#include <iostream>
#include <string>
#include <list>
#include <functional>
#include "entity.h"
#include "command_center.h"

int main() {
    Entity hero("Juan", 1, 100.0, 0, 0);
    std::cout << "Initial State: " << hero.getStateSnapshot() << "\n\n";
    CommandCenter center(hero);

    center.registerCommand("move", std::bind(cmd_move_free, std::ref(hero), std::placeholders::_1));
    center.registerCommand("set_level", std::bind(cmd_set_level_free, std::ref(hero), std::placeholders::_1));
    center.registerCommand("set_name", std::bind(cmd_set_name_free, std::ref(hero), std::placeholders::_1));

    auto healLambda = [&hero](const std::list<std::string>& args) {
        if (args.size() != 1) { std::cout << "[ERROR] heal requires 1 argument.\n"; return; }
        try { hero.setHealth(std::min(100.0, hero.getHealth() + std::stod(args.front()))); }
        catch (...) { std::cout << "[ERROR] Invalid heal value.\n"; }
    };
    center.registerCommand("heal", healLambda);

    auto statusLambda = [&hero](const std::list<std::string>&) {
        std::cout << "[STATUS] " << hero.getStateSnapshot() << "\n";
    };
    center.registerCommand("status", statusLambda);

    auto shieldLambda = [&hero](const std::list<std::string>& args) {
        if (args.size() != 1) { std::cout << "[ERROR] shield requires 1 argument.\n"; return; }
        try { hero.setHealth(std::min(120.0, hero.getHealth() + std::stod(args.front()))); }
        catch (...) { std::cout << "[ERROR] Invalid shield value.\n"; }
    };
    center.registerCommand("shield", shieldLambda);

    center.registerCommand("damage", DamageCommand(hero));
    center.registerCommand("buff", BuffCommand(hero));
    center.registerCommand("log_cmd", LogCommand(hero));

    MacroSteps macro1 = {{"heal", {"15.5"}}, {"status", {}}};
    center.registerMacro("heal_and_status", macro1);

    MacroSteps macro2 = {{"set_level", {"5"}}, {"move", {"10", "20"}}, {"status", {}}};
    center.registerMacro("level_up_and_move", macro2);

    MacroSteps macro3 = {{"damage", {"25"}}, {"buff", {"10"}}, {"set_name", {"Pedro"}}, {"status", {}}};
    center.registerMacro("combat_prep", macro3);

    std::cout << "--- Valid Commands ---\n";
    center.execute("move", {"10", "20"});
    center.execute("heal", {"30"});
    center.execute("damage", {"15.5"});
    center.execute("status", {});

    std::cout << "\n--- Invalid Commands ---\n";
    center.execute("fly", {"10"});
    center.execute("move", {"10"});
    center.execute("damage", {"abc"});

    std::cout << "\n--- Macros Execution ---\n";
    center.executeMacro("heal_and_status");
    center.executeMacro("level_up_and_move");
    center.executeMacro("combat_prep");

    MacroSteps badMacro = {{"nonexistent_cmd", {"test"}}};
    center.registerMacro("broken_macro", badMacro);
    center.executeMacro("broken_macro");

    std::cout << "\n--- Dynamic Removal ---\n";
    center.removeCommand("log_cmd");
    center.execute("log_cmd", {"Test after removal"});

    center.printHistory();
    std::cout << "\nFinal State: " << hero.getStateSnapshot() << "\n";

    return 0;
}
