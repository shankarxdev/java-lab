# Java Inheritance – Complete Guide

This document is a **complete guide to Java Inheritance** for learning, notes, and practice.

---

## 1. What is Inheritance?
Inheritance allows a class (child/subclass) to **acquire properties and behavior** of another class (parent/superclass).

**Key Points:**
- Enables **code reuse**
- Builds **hierarchical relationships**
- Supports **polymorphism**
- Represents **IS-A relationship**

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

## 2. Types of Inheritance in Java

### 2.1 Single Inheritance
One child class inherits from one parent class.

```java
class Animal {
    void eat() { System.out.println("Animal eats"); }
}
class Dog extends Animal {
    void bark() { System.out.println("Dog barks"); }
}
```

### 2.2 Multilevel Inheritance
A class is derived from a child class, forming a chain.

```java
class Animal {
    void eat() { System.out.println("Animal eats"); }
}
class Mammal extends Animal {
    void walk() { System.out.println("Mammal walks"); }
}
class Dog extends Mammal {
    void bark() { System.out.println("Dog barks"); }
}
```

### 2.3 Hierarchical Inheritance
Multiple child classes inherit from the same parent class.

```java
class Animal {
    void eat() { System.out.println("Animal eats"); }
}
class Dog extends Animal {
    void bark() { System.out.println("Dog barks"); }
}
class Cat extends Animal {
    void meow() { System.out.println("Cat meows"); }
}
```

### 2.4 Multiple Inheritance (Through Interfaces)
Java **does not allow multiple inheritance** with classes but supports it using interfaces.

```java
interface Animal {
    void eat();
}
interface Pet {
    void play();
}
class Dog implements Animal, Pet {
    public void eat() { System.out.println("Dog eats"); }
    public void play() { System.out.println("Dog plays"); }
}
```

---

## 3. `super` Keyword

- `super` is used to refer to **parent class members**.
- Can access **variables**, **methods**, or **constructors** of parent.

### Example: Accessing parent method
```java
class Animal {
    void eat() { System.out.println("Animal eats"); }
}
class Dog extends Animal {
    void eat() { System.out.println("Dog eats"); }
    void showParentEat() {
        super.eat(); // calls Animal's eat
    }
}
```

### Example: Constructor chaining with `super()`
```java
class Animal {
    Animal(String type) {
        System.out.println("Animal type: " + type);
    }
}
class Dog extends Animal {
    Dog() {
        super("Mammal");
        System.out.println("Dog created");
    }
}
```

---

## 4. Method Overriding

### Definition
Child class **redefines** a method of parent class with **same signature**.

**Rules:**
- Method name, parameters must be the same
- Return type can be covariant (child type)
- Cannot reduce visibility (e.g., from public to private)
- Cannot override `final` or `static` methods
- Use `@Override` annotation (optional but recommended)

### Example
```java
class Animal {
    void sound() { System.out.println("Animal sound"); }
}
class Cat extends Animal {
    @Override
    void sound() { System.out.println("Meow"); }
}
```

---

## 5. Constructor Chaining

- **Child constructor calls parent constructor** automatically using `super()`.
- Must be the **first statement** in child constructor.

### Example
```java
class Animal {
    Animal() { System.out.println("Animal created"); }
}
class Dog extends Animal {
    Dog() {
        super();
        System.out.println("Dog created");
    }
}
```

---

## 6. `this()` vs `super()`

| Feature           | `this()`                        | `super()`                          |
|------------------|---------------------------------|-----------------------------------|
| Purpose           | Call another constructor in same class | Call constructor of parent class  |
| First Statement?  | Yes                             | Yes                               |
| Usage             | Constructor chaining within class | Constructor chaining with parent  |

---

## 7. Advantages of Inheritance
- Code reusability
- Easy maintenance
- Supports polymorphism
- Establishes **IS-A** relationship
- Improves program organization

---

## 8. Interview-Level Notes
- Java supports **single, multilevel, hierarchical inheritance**
- **Multiple inheritance** with classes is not allowed
- Use `super()` to call parent constructors
- Overriding rules must be followed
- Understand `this()` vs `super()` for constructor chaining

---

## 9. Summary
- Inheritance allows **child classes to reuse parent behavior**
- Use `extends` keyword
- Constructor chaining: `super()` calls parent constructor
- Overriding allows runtime polymorphism
- Helps in building **hierarchical and maintainable code**

