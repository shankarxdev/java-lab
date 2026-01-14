# Java Abstraction – Complete Guide (Developer Ready)

This document is a **complete guide to Java Abstraction** for learning, notes, and practice.

---

## 1. What is Abstraction?
Abstraction in Java is the process of **hiding implementation details** and showing only **essential features** to the user.

- Achieved using **abstract classes** and **interfaces**
- Focuses on **what an object does** rather than **how it does it**

### Example:
```java
abstract class Vehicle {
    abstract void start(); // no implementation
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starting...");
    }
}
```

---

## 2. Abstract Classes
### Definition
- A class declared with `abstract` keyword
- Can contain **abstract methods** (no body) and **concrete methods** (with body)
- Cannot be instantiated directly

### Key Points
- Use **abstract classes** when classes share **common behavior**
- Can have **constructors, member variables, and methods**
- Subclasses **must override abstract methods** unless they are also abstract

### Example
```java
abstract class Shape {
    abstract void draw();
    void common() { System.out.println("This is a shape"); }
}

class Circle extends Shape {
    @Override
    void draw() { System.out.println("Drawing Circle"); }
}
```

---

## 3. Interfaces
### Definition
- Declared using `interface` keyword
- Can only contain **abstract methods** (before Java 8), **default methods**, **static methods**, and **constants**
- Achieves **100% abstraction** in older versions

### Key Points
- A class **implements an interface** using `implements`
- A class can **implement multiple interfaces** (supports multiple inheritance)
- Methods in interfaces are **implicitly public and abstract**

### Example
```java
interface Flyable {
    void fly();
}

class Bird implements Flyable {
    @Override
    public void fly() { System.out.println("Bird flying"); }
}
```

---

## 4. Abstract Class vs Interface
| Feature             | Abstract Class          | Interface                  |
|--------------------|------------------------|---------------------------|
| Methods             | Abstract + Concrete    | Abstract + default/static |
| Multiple Inheritance| No                     | Yes                       |
| Constructor         | Yes                    | No                        |
| Access Modifiers    | Any                    | public for methods (before Java 9) |
| Variables           | Instance + static      | public static final only  |

---

## 5. Default and Static Methods in Interface (Java 8+)
- **Default methods**: provide default implementation
- **Static methods**: belong to interface, called using interface name

```java
interface Drawable {
    default void defaultDraw() { System.out.println("Default Draw"); }
    static void staticDraw() { System.out.println("Static Draw"); }
}

class Rectangle implements Drawable {}

public class Test {
    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.defaultDraw(); // calls default implementation
        Drawable.staticDraw(); // calls static method
    }
}
```

---

## 6. Why Use Abstraction?
- Hides unnecessary details
- **Reduces complexity**
- Improves **code reusability**
- Enables **loose coupling** and better design
- Supports **polymorphism**

---

## 7. Real-World Examples
- **Bank Account**: Users see deposit/withdraw operations, not internal processing
- **Vehicle**: Start/stop operations without engine implementation
- **Payment Systems**: Different payment methods implement the same interface

---

## 8. Best Practices
- Use **abstract classes** for shared behavior and **interfaces** for capability/contract
- Keep interfaces focused on **specific behavior**
- Avoid including too many methods in one interface
- Prefer **composition over inheritance** for flexibility

---

## 9. Summary
- **Abstraction** hides internal implementation details
- Achieved using **abstract classes** or **interfaces**
- Abstract classes can have **fields and constructors**; interfaces cannot
- Interfaces support **multiple inheritance** and provide contracts
- Essential for **polymorphism**, **loose coupling**, and **code maintainability**

