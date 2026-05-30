#programming #genericProgramming
## Definition
A `static variable` is a variable is shared across all instances of a class.

> If i create 100 objects they don't get 100 different copies of the variable they get the same one. **A static member belongs to the class itself**

```c++
class Car {
	public:
	double speed;
	static int numCars;
	
	Car(double _speed): speed(_speed) {numCars++;}
}
```

### Declaring vs Defining
`static members` of a class have to be initialized outside the class. With the same syntax as creating a new variable, but inside a class.

```c++
int Car::numCars = 0
```

This is because when i add `static int numCars`, this is just the declaration, but if I add a `=` it will turn into a definition and each creation of an object will redefine the memory location.