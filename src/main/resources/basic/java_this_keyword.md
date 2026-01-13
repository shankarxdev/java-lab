# Java `this` Keyword Guide

This document is a **complete guide to the `this` keyword in Java** for learning, notes, and practice.

---

## 1. What is `this`?

The `this` keyword refers to the **current object** — the object whose method or constructor is being called.

- Used to **access instance variables and methods**
- Used in **constructors for chaining**
- Can be **passed as a parameter** or **returned** from a method

---

## 2. Access Current Object’s Instance Variables

When a **local variable shadows an instance variable**, `this` is used to differentiate.

```java
class Person {
    String name; // instance variable

    Person(String name) { // parameter shadows instance variable
        this.name = name; // refers to instance variable
    }

    void display() {
        System.out.println("Name: " + this.name);
    }
}

public class Test {
    public static void main(String[] args) {
        Person p = new Person("Alice");
        p.display(); // Output: Name: Alice
    }
}
```

---

## 3. Constructor Chaining with `this()`

- Call another constructor **within the same class**  
- Must be the **first statement** in the constructor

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

    void display() {
        System.out.println(name + " - " + age);
    }
}

public class Test {
    public static void main(String[] args) {
        Person p = new Person();
        p.display(); // Output: Unknown - 0
    }
}
```

---

## 4. Passing Current Object as Parameter

```java
class Printer {
    void print(Person p) {
        System.out.println("Name: " + p.name);
    }
}

class Person {
    String name;
    Person(String name) {
        this.name = name;
    }

    void show() {
        Printer printer = new Printer();
        printer.print(this); // pass current object
    }
}

public class Test {
    public static void main(String[] args) {
        Person p = new Person("Alice");
        p.show(); // Output: Name: Alice
    }
}
```

---

## 5. Returning Current Object (Method Chaining)

```java
class Person {
    String name;
    int age;

    Person setName(String name) {
        this.name = name;
        return this;
    }

    Person setAge(int age) {
        this.age = age;
        return this;
    }

    void display() {
        System.out.println(name + " - " + age);
    }
}

public class Test {
    public static void main(String[] args) {
        Person p = new Person();
        p.setName("Bob").setAge(25).display(); // Output: Bob - 25
    }
}
```

---

## 6. Access Current Class Methods

```java
class Person {
    void greet() {
        System.out.println("Hello");
    }

    void show() {
        this.greet(); // calls current object method
    }
}
```
- Optional; improves readability

---

## 7. `this` in Inner Classes

- Refers to **outer class object** when used inside inner classes

```java
class Outer {
    int x = 10;

    class Inner {
        int x = 20;

        void display() {
            System.out.println(x); // inner x
            System.out.println(this.x); // inner x
            System.out.println(Outer.this.x); // outer x
        }
    }
}

public class Test {
    public static void main(String[] args) {
        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();
        inner.display(); // Output : 20 20 10
}
```

---

## 8. Restrictions

- Cannot be used in **static methods or static context**
- Only valid for **instance methods, constructors, and instance blocks**

---

## 9. `this` vs `super`

| Keyword | Usage                                                                                |
|---------|--------------------------------------------------------------------------------------|
| `this`  | Refers to **current class object**                                                   |
| `super` | Refers to **parent class object**; access parent variables, methods, or constructors |

---

## 10. Summary

- `this` refers to the **current object**
- Resolves **variable name conflicts**
- Used for **constructor chaining (`this()`)**
- Can **pass or return the current object**
- Supports **method chaining**
- Cannot be used in **static methods**
- Useful in **inner classes** for clarity and reference

This guide covers **all essential uses of `this`** in Java for developers, including **best practices, examples, and advanced usage**.

