#include <iostream>
#include <fstream>
#include <string>
#include <map>
#include <iomanip>

// Solo para diagnóstico: No limpia, solo REPORTA
void findUniqueSpecialCharacters(const std::string& path) {
    std::ifstream file(path);
    if (!file.is_open()) {
        std::cerr << "Error abriendo archivo." << std::endl;
        return;
    }

    // Mapa para contar: <Secuencia de bytes, Frecuencia>
    std::map<std::string, int> specialChars;
    std::string line;

    while (std::getline(file, line)) {
        for (size_t i = 0; i < line.size(); ++i) {
            unsigned char c = (unsigned char)line[i];

            // Si el carácter no es ASCII estándar (0-127)
            if (c > 127) {
                std::string utf8_char;

                // Detectar cuántos bytes ocupa el carácter UTF-8
                if ((c & 0xE0) == 0xC0) { // 2 bytes
                    utf8_char = line.substr(i, 2);
                    i += 1;
                } else if ((c & 0xF0) == 0xE0) { // 3 bytes
                    utf8_char = line.substr(i, 3);
                    i += 2;
                } else if ((c & 0xF8) == 0xF0) { // 4 bytes
                    utf8_char = line.substr(i, 4);
                    i += 3;
                } else {
                    utf8_char = (char)c; // Byte huérfano
                }

                specialChars[utf8_char]++;
            }
            // Opcional: detectar símbolos raros que SÍ son ASCII (puntuación extraña)
            else if (!std::isalnum(c) && !std::isspace(c)) {
                std::string s(1, (char)c);
                specialChars[s]++;
            }
        }
    }

    // Imprimir reporte
    std::cout << std::left << std::setw(10) << "Char" << "Frecuencia" << std::endl;
    std::cout << "----------------------" << std::endl;
    for (auto const& [ch, count] : specialChars) {
        std::cout << std::left << std::setw(10) << ch << count << std::endl;
    }
}

int main() {
    std::cout << "Analizando dataset por caracteres especiales..." << std::endl;
    findUniqueSpecialCharacters("../data/wiki_movie_plots_deduped.csv");
    return 0;
}
