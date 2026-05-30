## Start
```cpp
#include <iostream>
#include <fstream>
#include <sstream>
#include <string>
#include <vector>
#include <unordered_map>
#include <unordered_set>
#include <cctype>
#include <algorithm>

// ─── CONFIGURACIÓN ────────────────────────────────────────────
const std::string CSV_PATH = "../data/wiki_movie_plots_deduped.csv";  // ajusta la ruta
```

A movie structure is created with all the columns of the csv
```cpp
// ─── ESTRUCTURA DE UNA PELÍCULA ──────────────────────────────
struct Movie {
    int id;
    std::string title;       // original (para mostrar)
    std::string synopsis;    // original
    std::string director;
    std::string cast;
    std::string genre;
    std::string releaseYear;
    // título y sinopsis normalizados (para indexar)
    std::vector<std::string> tokens;
};
```

## Cleaning
And a map of characters
```cpp
// ─── MAPA DE CARACTERES ACENTUADOS A ASCII ──────────────────
std::string removeAccents(const std::string& str) {
    static const std::unordered_map<std::string, std::string> utf8_map = {
        {"é", "e"}, {"á", "a"}, {"í", "i"}, {"ó", "o"}, {"ú", "u"},
        {"è", "e"}, {"à", "a"}, {"ì", "i"}, {"ò", "o"}, {"ù", "u"},
        {"ë", "e"}, {"ä", "a"}, {"ï", "i"}, {"ö", "o"}, {"ü", "u"},
        {"ê", "e"}, {"â", "a"}, {"î", "i"}, {"ô", "o"}, {"û", "u"},
        {"ñ", "n"}, {"ç", "c"}, {"ā", "a"}, {"ē", "e"}, {"ī", "i"}, {"ō", "o"}, {"ū", "u"},
        {"İ", "i"}, {"ı", "i"}, {"æ", "ae"}, {"œ", "oe"}, {"ø", "o"}, {"ß", "ss"},
        {"É", "e"}, {"Á", "a"}, {"Í", "i"}, {"Ó", "o"}, {"Ú", "u"}, {"Ñ", "n"}, {"Ç", "c"}
    };

    std::string result;
    result.reserve(str.size());

    for (size_t i = 0; i < str.size(); ++i) {
        unsigned char c = static_cast<unsigned char>(str[i]);

        // Si el byte tiene el bit más alto en 1 (c >= 128), es UTF-8
        if (c >= 0x80) {
            bool found = false;
            // Intentamos con 2 bytes (la mayoría de acentos y la raya larga)
            if (i + 1 < str.size()) {
                std::string utf8_char = str.substr(i, 2);
                auto it = utf8_map.find(utf8_char);
                if (it != utf8_map.end()) {
                    result += it->second;
                    i++;
                    found = true;
                }
            }

            // Si NO está en el mapa (como la raya larga o símbolos raros)
            if (!found) {
                // Si el carácter ocupa 3 bytes (como algunos símbolos de puntuación)
                // necesitamos saltar los bytes extra para no procesarlos como basura
                if ((c & 0xF0) == 0xE0) i += 2;      // Salta 3 bytes en total
                else if ((c & 0xF8) == 0xF0) i += 3; // Salta 4 bytes en total
                else if ((c & 0xE0) == 0xC0) i += 1; // Salta 2 bytes en total

                // Agregamos un espacio para separar palabras (ej: brother—in -> brother in)
                if (!result.empty() && result.back() != ' ') {
                    result += ' ';
                }
            }
        }
        else {
            result += c;   // conservar letras, dígitos, espacios, etc.
        }
    }
    return result;
}
```



```cpp
// ─── NORMALIZACIÓN COMPLETA DE TEXTO ─────────────────────────
std::string normalizeText(const std::string& raw) {
    std::string processed = removeAccents(raw);
    std::string clean;
    clean.reserve(processed.size());
    for (char c : processed) {
        unsigned char uc = static_cast<unsigned char>(c);
        if (std::isalnum(uc)) {
            clean += std::tolower(uc);
        } else if (std::isspace(uc)) {
            clean += ' ';
        } else {
            clean += ' ';   // <--- añadido
        }
    }
    // colapsar espacios múltiples
    std::string final;
    bool inSpace = false;
    for (char c : clean) {
        if (c == ' ') {
            if (!inSpace) {
                final += ' ';
                inSpace = true;
            }
        } else {
            final += c;
            inSpace = false;
        }
    }
    // eliminar espacio inicial/final
    size_t start = final.find_first_not_of(' ');
    if (start == std::string::npos) return "";
    size_t end = final.find_last_not_of(' ');
    return final.substr(start, end - start + 1);
}

// ─── TOKENIZACIÓN ─────────────────────────────────────────────
std::vector<std::string> tokenize(const std::string& text) {
    std::vector<std::string> tokens;
    std::istringstream iss(text);
    std::string token;
    while (iss >> token) {
        tokens.push_back(token);
    }
    return tokens;
}

// ─── PARSEO DE UNA LÍNEA CSV (soporta comillas) ──────────────
std::vector<std::string> parseCsvLine(const std::string& line) {
    std::vector<std::string> fields;
    std::string current;
    bool inQuotes = false;
    for (size_t i = 0; i < line.size(); ++i) {
        char c = line[i];
        if (inQuotes) {
            if (c == '"') {
                if (i + 1 < line.size() && line[i + 1] == '"') {
                    current += '"';   // comilla escapada
                    ++i;              // saltar la siguiente
                } else {
                    inQuotes = false;
                }
            } else {
                current += c;
            }
        } else {
            if (c == '"') {
                inQuotes = true;
            } else if (c == ',') {
                fields.push_back(current);
                current.clear();
            } else {
                current += c;
            }
        }
    }
    fields.push_back(current);
    return fields;
}

// ─── CARGA Y PRE‑PROCESAMIENTO ──────────────────────────────
std::vector<Movie> loadAndCleanMovies() {
    std::ifstream file(CSV_PATH);
    if (!file.is_open()) {
        std::cerr << "No se pudo abrir " << CSV_PATH << std::endl;
        return {};
    }

    std::string headerLine;
    std::getline(file, headerLine);  // ignorar cabecera

    std::vector<Movie> movies;
    std::string line;
    int movieId = 1;

    while (std::getline(file, line)) {
        auto fields = parseCsvLine(line);
        if (fields.size() < 8) continue;  // línea incompleta

        Movie m;
        m.id = movieId++;
        m.releaseYear = fields[0];
        m.title = fields[1];
        // fields[2] Origin/Ethnicity – no lo usamos en texto
        m.director = fields[3];
        m.cast = fields[4];
        m.genre = fields[5];
        // fields[6] Wiki Page – no indexamos
        m.synopsis = fields[7];

        // Concatenar título y sinopsis para búsqueda textual
        std::string fullText = m.title + " " + m.synopsis;
        std::string cleanText = normalizeText(fullText);
        m.tokens = tokenize(cleanText);

        // (Opcional) si quieres eliminar stopwords aquí, hazlo después de tokenizar
        // pero según la propuesta final, NO se eliminan

        movies.push_back(std::move(m));
    }
    return movies;
}

// ─── PRUEBA Y ESTADÍSTICAS −─────────────────────────────────
int main() {
    std::vector<Movie> movies = loadAndCleanMovies();
    std::cout << "Películas cargadas: " << movies.size() << '\n';

    // Construir vocabulario único (solo para estadísticas)
    std::unordered_set<std::string> vocabulary;
    for (const auto& m : movies) {
        for (const auto& token : m.tokens) {
            vocabulary.insert(token);
        }
    }
    std::cout << "Vocabulario único (tokens): " << vocabulary.size() << '\n';

    // Mostrar algunos ejemplos
    for (int i = 0; i < std::min(3, (int)movies.size()); ++i) {
        std::cout << "\n--- Película #" << movies[i].id << " ---\n";
        std::cout << "Título original: " << movies[i].title << '\n';
        std::cout << "Tokens: ";
        for (const auto& t : movies[i].tokens) std::cout << t << ' ';
        std::cout << '\n';
    }

    // Limpiar vocabulario en disco si quieres depurar
    std::ofstream vocabFile("vocabulary.txt");
    for (const auto& w : vocabulary) vocabFile << w << '\n';
    std::cout << "\nVocabulario guardado en vocabulary.txt\n";

    return 0;
}

```