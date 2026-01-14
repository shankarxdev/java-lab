# Java Polymorphism – Complete Guide (Developer Ready)

This document is a **complete guide to Java Polymorphism** for learning, notes, and practice.

---

## 1. What is Polymorphism?

Polymorphism means **one action, many forms**. In Java, it allows the same method or operator to behave differently depending on the context.

**Types of Polymorphism:**

1. **Compile-Time Polymorphism (Static)** – Method Overloading
2. **Runtime Polymorphism (Dynamic)** – Method Overriding

---

## 2. Compile-Time Polymorphism (Method Overloading)

### Definition

Method overloading happens when **methods have the same name** but different:

- Number of parameters
- Type of parameters
- Order of parameters

### Example

```java
class Calculator {
   int add(int a, int b) { return a + b; }
   double add(double a, double b) { return a + b; }
   int add(int a, int b, int c) { return a + b + c; }
}
```

### Key Rules

- Binding occurs at **compile-time**
- Return type **can differ**
- Private, static, and final methods **can be overloaded**
- Only the **parameter list** must differ

---

## 3. Runtime Polymorphism (Method Overriding)

### Definition

Method overriding occurs when a **child class provides its own implementation** of a method defined in a parent class.

### Rules

- Same method name, parameters
- Return type can be covariant (child type)
- Cannot reduce access modifier
- Cannot override `final`, `static`, or `private` methods
- Use `@Override` annotation

### Why `private`, `static`, and `final` methods cannot be overridden

1. `private` **methods**

   - Belong only to the defining class and are **not visible to subclasses**.
   - Overriding requires subclass visibility; private methods **cannot be overridden**.
   - Subclass can declare a method with the same name, but it is **method hiding**, not overriding.

2. `final` **methods**

   - Cannot be changed once defined.
   - Overriding would require changing behavior, which is disallowed.

3. `static` **methods**

   - Belong to the **class**, not instances.
   - Overriding works with instance methods at runtime, but static methods are **resolved at compile-time**.
   - Declaring a static method with the same name in a subclass is **method hiding**, not overriding.

### Example

```java
class Parent {
    private void privateMethod() { System.out.println("Parent private"); }
    final void finalMethod() { System.out.println("Parent final"); }
    static void staticMethod() { System.out.println("Parent static"); }
}

class Child extends Parent {
    void privateMethod() { System.out.println("Child private"); } // new method, not override
    // void finalMethod() {} // ❌ compile error
    static void staticMethod() { System.out.println("Child static"); } // method hiding
}

public class Test {
    public static void main(String[] args) {
        Parent p = new Child();
        // p.privateMethod(); // not visible
        p.finalMethod(); // calls Parent finalMethod
        p.staticMethod(); // calls Parent staticMethod (compile-time binding)
    }
}
```

---

## 4. Reference and Object Types

Java polymorphism behavior depends on **reference type** and **object type**.

| Reference Type | Object Type | Example                      | Notes                                                |
|----------------|-------------|------------------------------|------------------------------------------------------|
| Parent         | Parent      | `Animal a = new Animal();`   | Normal behavior, parent method called                |
| Parent         | Child       | `Animal a = new Dog();`      | Upcasting, overridden child method called at runtime |
| Child          | Child       | `Dog d = new Dog();`         | Normal behavior, child method called                 |
| Child          | Parent      | `Dog d = (Dog)new Animal();` | ❌ Illegal, compile-time error                        |

### Example Code

```java
class Animal {
    void sound() { System.out.println("Animal sound"); }
}
class Dog extends Animal {
    @Override
    void sound() { System.out.println("Bark"); }
}

public class Test {
    public static void main(String[] args) {
        Animal a1 = new Animal();
        a1.sound(); // Animal sound

        Animal a2 = new Dog();
        a2.sound(); // Bark

        Dog d1 = new Dog();
        d1.sound(); // Bark

        // Dog d2 = (Dog) new Animal(); // ❌ Illegal
    }
}
```

---

## 5. Upcasting and Downcasting

- **Upcasting:** Parent reference points to a child object (safe and automatic)
- **Downcasting:** Parent reference cast back to child reference (requires `instanceof` check)

```java
if(a2 instanceof Dog) {
Dog d2 = (Dog) a2;
    d2.sound();
}
```

---

## 6. Covariant Return Type

A child class can override a method to return a **more specific type** than the parent.

```java
class A { A get() { return this; } }
class B extends A { @Override B get() { return this; } }
```

---

## 7. Method Overloading vs Overriding

| Feature              | Overloading  | Overriding      |
|----------------------|--------------|-----------------|
| Binding              | Compile-time | Runtime         |
| Class                | Same class   | Parent-child    |
| Parameters           | Must differ  | Must be same    |
| Return type          | Can differ   | Covariant only  |
| Access               | Any          | Cannot reduce   |
| static/final/private | Can overload | Cannot override |

---

## 8. Dynamic Method Dispatch

Mechanism by which Java resolves overridden method calls at **runtime** using **object type**.

---

## 9. Real-World Examples

- Payment System, Animal behavior, Driver example

---

## 10. Advantages of Polymorphism

- Enables **loose coupling**
- Code **flexibility and reusability**
- Supports **dynamic behavior**
- Simplifies code maintenance

---

## 11. Interview-Level Notes

- Polymorphism allows one interface to be used for different objects
- Overloading is compile-time, overriding is runtime
- Upcasting is safe, downcasting may require `instanceof`
- Polymorphism works with **method overriding, interfaces, and abstract classes**
- Constructor overloading is not runtime polymorphism
- **Private, static, and final methods cannot be overridden** – explained above

---

## 12. Summary

- **Compile-time polymorphism:** Method overloading, resolved at compile time
- **Runtime polymorphism:** Method overriding, resolved at runtime
- **Reference-object types** affect behavior (parent/child reference and object combinations)
- Polymorphism enables **dynamic behavior, code flexibility, and loose coupling**

