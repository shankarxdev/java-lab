# Java `super` Keyword Guide

This document is a **complete guide to the **``** keyword in Java** for learning, notes, and practice.

---

## 1. What is `super`?

The `super` keyword in Java is used to **refer to the parent (super) class** of the current object.

- Used to **access variables, methods, and constructors** of the parent class.
- Helps **avoid ambiguity** when child class variables shadow parent class variables.
- Must follow **rules when used in constructors**.

---

## 2. Access Parent Class Instance Variables

When the **child class variable has the same name** as the parent class, `super` is used to refer to the parent’s variable.

```java
class Parent {
    int x = 10;
}

class Child extends Parent {
    int x = 20;

    void show() {
        System.out.println(x);         // child x
        System.out.println(super.x);   // parent x
    }
}

public class Test {
    public static void main(String[] args) {
        Child c = new Child();
        c.show();
    }
}
```

**Output:**

```
20
10
```

---

## 3. Access Parent Class Methods

You can call a **parent class method** using `super.methodName()` even if it is overridden in the child class.

```java
class Parent {
    void greet() {
        System.out.println("Hello from Parent");
    }
}

class Child extends Parent {
    void greet() {
        System.out.println("Hello from Child");
    }

    void show() {
        super.greet(); // call parent method
        greet();       // call child method
    }
}

public class Test {
    public static void main(String[] args) {
        Child c = new Child();
        c.show();
    }
}
```

**Output:**

```
Hello from Parent
Hello from Child
```

---

## 4. Call Parent Class Constructor

Use `super()` to **call the parent class constructor**.

- Must be the **first statement** in the child class constructor.
- Can also pass parameters: `super(args)`.

```java
class Parent {
    Parent() {
        System.out.println("Parent constructor");
    }

    Parent(String msg) {
        System.out.println("Parent says: " + msg);
    }
}

class Child extends Parent {
    Child() {
        super("Hi"); // call parent parameterized constructor
        System.out.println("Child constructor");
    }
}

public class Test {
    public static void main(String[] args) {
        Child c = new Child();
    }
}
```

**Output:**

```
Parent says: Hi
Child constructor
```

---

## 5. Constructor Chaining with `super()`

- `super()` is used for **chaining constructors up the hierarchy**.
- If not explicitly called, Java inserts a **default **``** call** to the parent constructor.

```java
class Parent {
    Parent() {
        System.out.println("Parent constructor");
    }
}

class Child extends Parent {
    Child() {
        System.out.println("Child constructor");
    }
}

public class Test {
    public static void main(String[] args) {
        Child c = new Child();
    }
}
```

**Output:**

```
Parent constructor
Child constructor
```

✅ **Explanation:** Parent constructor runs **first**, even though `super()` was not written explicitly.

---

## 6. Restrictions

1. `super` **cannot be used in static context**.
2. `super()` **must be the first statement** in a constructor if used.
3. Can only access **accessible (public/protected/default) parent members**.

---

## 7. `super` vs `this`

| Keyword | Usage                                      |
| ------- | ------------------------------------------ |
| `super` | Refers to **parent class members**         |
| `this`  | Refers to **current class object members** |

---

## 8. Summary

- `super` is used to **access parent class variables, methods, and constructors**.
- Resolves **name conflicts** between parent and child class variables.
- Enables **constructor chaining** up the inheritance hierarchy.
- Cannot be used in **static methods** and must be **first statement in constructors** if calling `super()`.

This guide covers **all essential uses of **`` in Java for developers, including **best practices, examples, outputs, and advanced usage**.

