#include <iostream>
#include <string>

class AffineCipher {
public:
    AffineCipher(int a, int b) : a_(a), b_(b) {}

    char operator()(char x) const {
        if (x >= 'A' && x <= 'Z') {
            return ((a_ * (x - 'A') + b_) % 26) + 'A';
        } else {
            return x;
        }
    }

private:
    int a_;
    int b_;
};

int main() {
    AffineCipher cipher(7, 3);

    std::string plaintext = "HOLA";
    std::string ciphertext;

    for (char c : plaintext) {
        ciphertext += cipher(c);
    }

    std::cout << "Texto cifrado: " << ciphertext << std::endl; // AXCD

    return 0;
}
