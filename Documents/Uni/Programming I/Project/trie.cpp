#include <iostream>
#include <fstream>
#include <sstream>
#include <string>
#include <vector>
#include <unordered_map>
#include <unordered_set>
#include <cctype>
#include <algorithm>
#include <chrono>

// CONFIGURACIÓN
const std::string CSV_PATH = "data/wiki_movie_plots_deduped.csv";

// ESTRUCTURA DE UNA PELÍCULA
struct Movie {
    int id;
    std::string title;
    std::string synopsis;
    std::string director;
    std::string cast;
    std::string genre;
    std::string releaseYear;
    std::string titleNormalized;
};

// MAPA DE CARACTERES
std::string removeAccents(const std::string& str) {
    static const std::unordered_map<std::string, std::string> utf8_map = {
        {"é","e"},{"á","a"},{"í","i"},{"ó","o"},{"ú","u"},
        {"è","e"},{"à","a"},{"ì","i"},{"ò","o"},{"ù","u"},
        {"ë","e"},{"ä","a"},{"ï","i"},{"ö","o"},{"ü","u"},
        {"ê","e"},{"â","a"},{"î","i"},{"ô","o"},{"û","u"},
        {"ñ","n"},{"ç","c"},{"ā","a"},{"ē","e"},{"ī","i"},{"ō","o"},{"ū","u"},
        {"İ","i"},{"ı","i"},{"æ","ae"},{"œ","oe"},{"ø","o"},{"ß","ss"},
        {"É","e"},{"Á","a"},{"Í","i"},{"Ó","o"},{"Ú","u"},{"Ñ","n"},{"Ç","c"}
    };
    std::string result;
    result.reserve(str.size());
    for (size_t i = 0; i < str.size(); ++i) {
        unsigned char c = static_cast<unsigned char>(str[i]);
        if (c >= 0x80) {
            bool found = false;
            if (i + 1 < str.size()) {
                std::string utf8_char = str.substr(i, 2);
                auto it = utf8_map.find(utf8_char);
                if (it != utf8_map.end()) {
                    result += it->second;
                    i++;
                    found = true;
                }
            }
            if (!found) {
                if ((c & 0xF0) == 0xE0) i += 2;
                else if ((c & 0xF8) == 0xF0) i += 3;
                else if ((c & 0xE0) == 0xC0) i += 1;
                if (!result.empty() && result.back() != ' ') result += ' ';
            }
        } else {
            result += c;
        }
    }
    return result;
}

std::string normalizeText(const std::string& raw) {
    std::string processed = removeAccents(raw);
    std::string clean;
    clean.reserve(processed.size());
    for (char c : processed) {
        unsigned char uc = static_cast<unsigned char>(c);
        if (std::isalnum(uc)) clean += std::tolower(uc);
        else if (std::isspace(uc)) clean += ' ';
        else clean += ' ';
    }
    std::string final;
    bool inSpace = false;
    for (char c : clean) {
        if (c == ' ') {
            if (!inSpace) { final += ' '; inSpace = true; }
        } else {
            final += c; inSpace = false;
        }
    }
    size_t start = final.find_first_not_of(' ');
    if (start == std::string::npos) return "";
    size_t end = final.find_last_not_of(' ');
    return final.substr(start, end - start + 1);
}

std::vector<std::string> tokenize(const std::string& text) {
    std::vector<std::string> tokens;
    std::istringstream iss(text);
    std::string token;
    while (iss >> token) tokens.push_back(token);
    return tokens;
}

std::vector<std::string> parseCsvLine(const std::string& line) {
    std::vector<std::string> fields;
    std::string current;
    bool inQuotes = false;
    for (size_t i = 0; i < line.size(); ++i) {
        char c = line[i];
        if (inQuotes) {
            if (c == '"') {
                if (i + 1 < line.size() && line[i + 1] == '"') {
                    current += '"'; ++i;
                } else {
                    inQuotes = false;
                }
            } else current += c;
        } else {
            if (c == '"') inQuotes = true;
            else if (c == ',') { fields.push_back(current); current.clear(); }
            else current += c;
        }
    }
    fields.push_back(current);
    return fields;
}

// CARGA Y PRE‑PROCESAMIENTO
std::vector<Movie> loadAndCleanMovies() {
    std::ifstream file(CSV_PATH);
    if (!file.is_open()) {
        std::cerr << "No se pudo abrir " << CSV_PATH << std::endl;
        return {};
    }
    std::string header;
    std::getline(file, header);
    std::vector<Movie> movies;
    int movieId = 1;
    std::string record;
    int quoteCount = 0;
    std::string line;
    while (std::getline(file, line)) {
        for (char c : line) if (c == '"') quoteCount++;
        if (!record.empty()) record += '\n';
        record += line;
        if (quoteCount % 2 == 0) {
            auto fields = parseCsvLine(record);
            record.clear();
            quoteCount = 0;
            if (fields.size() < 8) continue;
            Movie m;
            m.id = movieId++;
            m.title = fields[1];
            m.director = fields[3];
            m.cast = fields[4];
            m.genre = fields[5];
            m.synopsis = fields[7];
            m.releaseYear = fields[0];
            if (m.title.empty() || m.title.find_first_not_of(" ") == std::string::npos) continue;
            m.titleNormalized = normalizeText(m.title);
            movies.push_back(std::move(m));
        }
    }
    return movies;
}

// SUFFIX TRIE
class SuffixTrie {
public:
    struct Node {
        std::unordered_map<char, Node*> children;
        std::unordered_set<int> titleIds;   // IDs de títulos que contienen la subcadena
    };
    Node* root;
    SuffixTrie() { root = new Node(); }

    // Inserta un título completo (normalizado) y le asigna su ID
    void insert(const std::string& title, int movieId) {
        for (size_t i = 0; i < title.size(); ++i) {
            Node* node = root;
            for (size_t j = i; j < title.size(); ++j) {
                char c = title[j];
                if (!node->children[c]) node->children[c] = new Node();
                node = node->children[c];
                node->titleIds.insert(movieId);
            }
        }
    }

    // Devuelve los IDs de películas cuyo título contiene la subcadena exacta "query"
    std::unordered_set<int> search(const std::string& query) const {
        Node* node = root;
        for (char c : query) {
            auto it = node->children.find(c);
            if (it == node->children.end()) return {};
            node = it->second;
        }
        return node->titleIds;
    }

    ~SuffixTrie() { clear(root); }
    void clear(Node* node) {
        for (auto& p : node->children) clear(p.second);
        delete node;
    }
};

// ─── MOTOR DE BÚSQUEDA (una sola estructura) ──────────────
class SearchEngine {
public:
    SuffixTrie trie;
    std::vector<Movie> movies;

    void build(std::vector<Movie>& movieList) {
        movies = std::move(movieList);
        std::cout << "Construyendo Suffix Trie para " << movies.size() << " títulos...\n";
        auto start = std::chrono::steady_clock::now();
        for (const auto& m : movies) {
            trie.insert(m.titleNormalized, m.id);
        }
        auto end = std::chrono::steady_clock::now();
        std::cout << "Trie construido en "
                  << std::chrono::duration_cast<std::chrono::seconds>(end - start).count()
                  << " segundos.\n";
    }

    // Búsqueda unificada: si la consulta tiene varios tokens, los une con OR
    std::vector<const Movie*> search(const std::string& cleanQuery) {
        auto tokens = tokenize(cleanQuery);
        if (tokens.empty()) return {};
        std::unordered_set<int> resultIds;
        for (const auto& token : tokens) {
            auto partial = trie.search(token);
            resultIds.insert(partial.begin(), partial.end());
        }
        std::vector<const Movie*> results;
        for (int id : resultIds) {
            if (id > 0 && id <= static_cast<int>(movies.size()))
                results.push_back(&movies[id - 1]);
        }
        return results;
    }
};

// ─── INTERFAZ SIMPLIFICADA ────────────────────────────────
void showResults(const std::vector<const Movie*>& results, size_t from, size_t to) {
    for (size_t i = from; i < to && i < results.size(); ++i) {
        const Movie* m = results[i];
        std::cout << i + 1 << ". " << m->title << " (" << m->releaseYear << ")\n";
        if (!m->synopsis.empty()) {
            std::cout << "   " << m->synopsis.substr(0, 120) << "...\n";
        }
    }
}

void interactiveSearch(SearchEngine& engine) {
    std::string input;
    std::cout << "\n=== BÚSQUEDA POR TÍTULO ===\n";
    std::cout << "Ingrese palabra, subcadena o frase (o 'quit' para salir).\n";
    while (true) {
        std::cout << ">> ";
        std::getline(std::cin, input);
        if (input == "quit") break;

        std::string clean = normalizeText(input);
        if (clean.empty()) {
            std::cout << "(consulta vacía)\n";
            continue;
        }

        std::vector<const Movie*> results = engine.search(clean);
        if (results.empty()) {
            std::cout << "Sin resultados.\n";
            continue;
        }

        std::cout << "\nEncontradas " << results.size() << " películas.\n";
        size_t shown = 0;
        while (shown < results.size()) {
            size_t next = std::min(shown + 5, results.size());
            showResults(results, shown, next);
            shown = next;
            if (shown < results.size()) {
                std::cout << "Mostrar más (m) / Salir (s): ";
                std::string opt;
                std::getline(std::cin, opt);
                if (opt == "s") break;
            }
        }
    }
}

// ─── MAIN ──────────────────────────────────────────────────
int main() {
    std::cout << "Cargando películas..." << std::endl;
    auto start = std::chrono::steady_clock::now();
    std::vector<Movie> movies = loadAndCleanMovies();
    auto end = std::chrono::steady_clock::now();
    std::cout << "Cargadas " << movies.size() << " películas en "
              << std::chrono::duration_cast<std::chrono::seconds>(end - start).count()
              << " segundos.\n";

    SearchEngine engine;
    engine.build(movies);

    interactiveSearch(engine);
    return 0;
}
