# Java OOP – 4 Pillars Guide

This document is a **complete guide to Java OOP's 4 pillars** for learning, notes, and practice. Each pillar includes definition, key points, and examples.

---

## 1. Encapsulation
### Definition
Encapsulation is the concept of **wrapping data (variables) and methods inside a class** and **hiding the internal details**.

### Key Points
- Use **private** variables
- Provide **public getters and setters**
- Protects data and controls access

### Example
```java
class Person {
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
```

---

## 2. Inheritance
### Definition
Inheritance allows a class (child) to **reuse properties and methods** of another class (parent).

### Key Points
- Use `extends` keyword
- Supports code reuse
- Supports polymorphism

### Example
```java
class Animal {
    void eat() {
        System.out.println("Animal eats");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}

public class Test {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat(); // inherited from Animal
        d.bark();
    }
}
```

---

## 3. Polymorphism
### Definition
Polymorphism allows **one method to have multiple forms**.

### Key Points
- **Compile-time polymorphism** → Method Overloading
- **Runtime polymorphism** → Method Overriding
- Supports dynamic behavior

### Compile-Time Example
```java
class Calculator {
    int add(int a, int b) { return a + b; }
    double add(double a, double b) { return a + b; }
}
```

### Runtime Example
```java
class Animal {
    void sound() { System.out.println("Animal sound"); }
}

class Cat extends Animal {
    @Override
    void sound() { System.out.println("Meow"); }
}

public class Test {
    public static void main(String[] args) {
        Animal a = new Cat(); // upcasting
        a.sound(); // Meow
    }
}
```

---

## 4. Abstraction
### Definition
Abstraction hides **implementation details** and exposes only **essential functionality**.

### Key Points
- Achieved via **abstract classes** or **interfaces**
- Supports loose coupling and flexible design

### Abstract Class Example
```java
abstract class Vehicle {
    abstract void start();
}

class Car extends Vehicle {
    void start() {
        System.out.println("Car started");
    }
}
```

### Interface Example
```java
interface Engine {
    void start();
}

class DieselEngine implements Engine {
    public void start() {
        System.out.println("Diesel Engine Started");
    }
}
```

---

## Summary Table
| Pillar        | Meaning                                     |
|---------------|---------------------------------------------|
| Encapsulation | Hiding data and providing controlled access |
| Inheritance   | Reuse parent class properties and methods   |
| Polymorphism  | One method, multiple forms                  |
| Abstraction   | Hide implementation, expose only essentials |

---

