#include <iostream>
#include <vector>

class ValueGen {
public:
    ~ValueGen() {}
    ValueGen* clonar() const { return nullptr; }
    void* obtener_void() { return nullptr; }
    void print(std::ostream& os) const {}
};

template<typename T>
class Value : public ValueGen {
private:
    void* ptr;
public:
    Value(T val) : ptr(new T(val)) {}
    ~Value() { delete static_cast<T*>(ptr); }
    ValueGen* clonar() const {
        return new Value<T>(*static_cast<const T*>(ptr));
    }
    void* obtener_void() { return ptr; }
    void print(std::ostream& os) const {
        os << *static_cast<T*>(ptr);
    }
};

class Setter {
private:
    ValueGen*& ref;
public:
    Setter(ValueGen*& p) : ref(p) {}
    template<typename T>
    void operator=(T val) {
        delete ref;
        ref = new Value<T>(val);
    }
};

class List {
public:
    std::vector<ValueGen*> elems;
    List() = default;
    ~List() {
        for(auto e : elems) delete e;
    }
    List(const List& o) {
        for(auto e : o.elems) elems.push_back(e->clonar());
    }
    template<typename T>
    void push_back(T val) { elems.push_back(new Value<T>(val)); }
    Setter operator[](size_t i) { return Setter(elems[i]); }
};

std::ostream& operator<< (std::ostream& os, const List& obj) {
    os << "[ ";
    for(auto e : obj.elems) {
        e->print(os);
        os << ", ";
    }
    os << " ]";
    return os;
}

int main() {
    List a;
    a.push_back(100);
    a.push_back(200);

    List b(a);
    std::cout << b<< std::endl;

    return 0;
}
