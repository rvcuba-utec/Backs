#include <iostream>

template<typename T>
class ResourceTracker {
    static int totalInstances;

    public:
    ResourceTracker() {totalInstances++;}
    ~ResourceTracker() {totalInstances--;}
    static int getTotalInstances() {return totalInstances;}
};

template<typename T>
int ResourceTracker<T>::totalInstances = 0;

int main() {
    ResourceTracker<int> a1;
    ResourceTracker<int> a2;
    ResourceTracker<int> a3;
    ResourceTracker<double> b1;
    ResourceTracker<double> b2;

    std::cout << "Total instances of int: " << ResourceTracker<int>::getTotalInstances() << std::endl;
    std::cout << "Total instances of double: " << ResourceTracker<double>::getTotalInstances() << std::endl;

    return 0;
}
