# Java Constructors Guide

This document is a **complete guide to Java constructors** for learning, notes, and practice.

---

## 1. What is a Constructor?

A **constructor** is a special method used to **initialize objects**.

**Key Points:**
- Name must **match the class name**
- **No return type**, not even void
- Called **automatically** when an object is created
- Used to **set initial values** of object attributes

```java
class Person {
    String name;

    // Constructor
    Person(String n) {
        name = n;
    }
}
```

---

## 2. Types of Constructors

| Type                      | Description                                                               | Example                              |
|---------------------------|---------------------------------------------------------------------------|--------------------------------------|
| Default Constructor       | No parameters; provided automatically if none defined                     | `Person() {}`                        |
| Parameterized Constructor | Takes arguments to initialize objects                                     | `Person(String name)`                |
| Overloaded Constructor    | Multiple constructors with different parameters                           | `Person() {}`, `Person(String n) {}` |
| Private Constructor       | Constructor with `private` modifier; used in Singleton or utility classes | `private Person() {}`                |

### Example: Default & Parameterized Constructors
```java
class Car {
    String model;

    Car() {           // Default
        model = "Unknown";
    }

    Car(String m) {  // Parameterized
        model = m;
    }
}
```

---

## 3. Constructor Overloading

**Multiple constructors** in the same class with different **parameter lists**.

```java
class Person {
    String name;
    int age;

    Person() {
        name = "Unknown";
        age = 0;
    }

    Person(String n) {
        name = n;
        age = 0;
    }

    Person(String n, int a) {
        name = n;
        age = a;
    }
}
```

---

## 4. Constructor Chaining

Calling one constructor from another:

### Using `this()`
```java
class Person {
    String name;
    int age;

    Person() {
        this("Unknown", 0); // calls parameterized constructor
    }

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```

### Using `super()` (Inheritance)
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

## 5. Private Constructors

Used for:
- **Singleton Pattern** → only one object allowed
- **Utility classes** → prevent instantiation

### Singleton Example
```java
class Singleton {
    private static Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {
        if(instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
```

### Utility Class Example
```java
class MathUtils {
    private MathUtils() {}

    public static int square(int x) {
        return x * x;
    }
}
```

---

## 6. Constructor vs Method

| Feature              | Constructor       | Method          |
|----------------------|-------------------|-----------------|
| Name                 | Must match class  | Any name        |
| Return type          | None              | Has return type |
| Called automatically | Yes               | No              |
| Purpose              | Initialize object | Perform actions |

---

## 7. Key Rules

1. Constructor name **must match the class name**
2. **No return type**
3. Can be **overloaded**
4. **Called automatically** on object creation
5. `this()` or `super()` must be **first statement** if used
6. If any constructor is defined, Java **does not provide default constructor**

---

## 8. Summary

- **Default constructor** → initializes objects with default values
- **Parameterized constructor** → initializes objects with custom values
- **Overloaded constructors** → multiple ways to create object
- **Constructor chaining** → reuse constructors (`this()` / `super()`)
- **Private constructor** → used in Singleton / utility classes
- **Instance vs static methods** → constructors belong to instances, called automatically



