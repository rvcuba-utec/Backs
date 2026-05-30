#include <iostream>
#include <vector>

class ValueGen {
public:
    virtual ~ValueGen() = default;
    virtual ValueGen* clonar() const = 0;
    virtual void* obtener_void() = 0;

    virtual void print(std::ostream& os) const = 0;
};

template<typename T>
class Value : public ValueGen {
private:
    void* ptr;
public:
    Value(T val) : ptr(new T(val)) {}
    ~Value() override { delete static_cast<T*>(ptr); }
    ValueGen* clonar() const override {
        return new Value<T>(*static_cast<const T*>(ptr));
    }
    void* obtener_void() override { return ptr; }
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
private:
    std::vector<ValueGen*> elems;
public:
    friend std::ostream& operator<< (std::ostream& os, const List& obj);

    List() = default;
    ~List() {
        for(auto e : elems) delete e;
    }
    List(const List& o) {
        for(auto e : o.elems) elems.push_back(e->clonar());
    }
    List& operator=(const List& other) {
        if (this == &other) {return *this;}

        for(auto e : elems) delete e;
        elems.clear();
        for(auto e : other.elems) elems.push_back(e->clonar());
        return *this;
    }
    template<typename T>
    void push_back(T val) { elems.push_back(new Value<T>(val)); }
    template<typename T>
    void insert(size_t pos, T val) {
        elems.insert(elems.begin() + pos, new Value<T>(val));
    }
    Setter operator[](size_t i) {
        return Setter(elems[i]);
    }
    template<typename T>
    T& get(size_t i) {
        return *static_cast<T*>(elems[i]->obtener_void());
    }
    size_t size() const { return elems.size(); }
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
    a.push_back(3);
    a.push_back("T val");
    a.push_back(3.2005);
    List b(a);
    b.push_back(3);
    b.push_back(a);
    b.push_back(a);
    b[4] = 0;
    std::cout << b << std::endl;
    return 0;
}
