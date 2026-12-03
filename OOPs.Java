# Java OOP Concepts — Short Notes

Object-oriented programming (OOP) organizes code around objects that hold data and provide behavior.

## Class and object

- **Class:** a blueprint defining fields (state) and methods (behavior).
- **Object:** an instance of a class, created with `new`.

```java
class Car {
    String model;
    void drive() { System.out.println("Driving"); }
}

Car car = new Car();
car.model = "Civic";
car.drive();
```

## Four main principles

1. **Encapsulation:** keep data and related methods together; restrict direct access to fields. Use `private` fields and public methods when controlled access is needed.
   ```java
   class Account {
       private double balance;
       public double getBalance() { return balance; }
   }
   ```

2. **Abstraction:** expose what an object can do while hiding implementation details. Java uses abstract classes and interfaces to define common behavior.
   ```java
   interface Printable { void print(); }
   ```

3. **Inheritance:** create a class from another class with `extends`; the child inherits accessible behavior and can add or override methods.
   ```java
   class Animal { void speak() { } }
   class Dog extends Animal { @Override void speak() { System.out.println("Woof"); } }
   ```

4. **Polymorphism:** use a parent type or interface to refer to different object types; the actual object's overridden method runs.
   ```java
   Animal pet = new Dog();
   pet.speak(); // calls Dog's implementation
   ```

## Key terms

- **Constructor:** initializes a new object; its name matches the class and it has no return type.
- **`this`:** refers to the current object.
- **`super`:** refers to the parent-class part; can call a parent constructor or method.
- **Overloading:** same method name, different parameter list (chosen at compile time).
- **Overriding:** subclass provides a replacement implementation (chosen at runtime for instance methods).
- **Interface:** a contract a class can implement; a class can implement multiple interfaces.
- **Abstract class:** cannot be instantiated directly; can combine shared state and abstract or implemented methods.
- **Composition:** one object contains or uses another object; often a flexible alternative to inheritance.

## Quick distinction

| Concept | Main idea |
|---|---|
| Encapsulation | Protect and control access to an object's state |
| Abstraction | Show essential operations, hide implementation details |
| Inheritance | Reuse or specialize behavior through a parent-child relationship |
| Polymorphism | One parent/interface type, different object-specific behavior |

**Remember:** prefer private fields, use `@Override` for overridden methods, and use inheritance for a true “is-a” relationship. Use composition for a “has-a” relationship.
