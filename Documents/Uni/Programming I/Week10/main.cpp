#include <iostream>

class Session {
    public:
        static Session* get() {
            if (ses ==nullptr) {
                int pw;
                std::cout << "Password "; std::cin >> pw;

                if (pw == 1234) {
                    ses = new Session;
                }
            }
        }
        void view() {
            std::cout << "Ingresaste a la app...\n";
        }

    private:
        static Session* ses;
        Session() {}
};
