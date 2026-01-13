# Java Static vs Instance Variables and Methods

This document explains everything you need to know about **static** and **instance** variables and methods in Java, with examples and memory visualizations.

---

## 1. Instance vs Static Variables

| Feature | Instance Variable | Static Variable |
|---------|-----------------|----------------|
| Belongs to | Object (each object has its own copy) | Class (shared across all objects) |
| Memory | Separate for each object | Only one copy in memory |
| Access | Through object: `obj.var` | Through class: `ClassName.var` (can use object, not recommended) |
| Lifecycle | Exists as long as the object exists | Exists as long as the program/class is loaded |

### Example:
```java
class Person {
    String name;           // instance variable
    static int population; // static variable

    Person(String name) {
        this.name = name;
        population++; // increments shared population for each new object
    }
}

public class Test {
    public static void main(String[] args) {
        Person p1 = new Person("Alice");
        Person p2 = new Person("Bob");

        System.out.println(p1.name);       // Alice
        System.out.println(p2.name);       // Bob
        System.out.println(Person.population); // 2
    }
}
```

**Explanation:**
- `name` is unique per object.
- `population` is shared across all objects.

---

## 2. Instance vs Static Methods

| Feature | Instance Method | Static Method |
|---------|----------------|---------------|
| Belongs to | Object | Class |
| Access | Can use instance & static variables | Can only use static variables directly |
| Call | `obj.method()` | `ClassName.method()` |
| `this` keyword | Available | Not available |

### Example:
```java
class Calculator {
    int value;          // instance variable
    static int count;   // static variable

    Calculator(int value) {
        this.value = value;
        count++;
    }

    int doubleValue() {       // instance method
        return value * 2;     // can access instance variable
    }

    static int getCount() {   // static method
        return count;         // can access static variable
        // return value;     // ❌ Cannot access instance variable
    }
}

public class Test {
    public static void main(String[] args) {
        Calculator c1 = new Calculator(5);
        Calculator c2 = new Calculator(10);

        System.out.println(c1.doubleValue()); // 10
        System.out.println(c2.doubleValue()); // 20

        System.out.println(Calculator.getCount()); // 2
    }
}
```

**Explanation:**
- `doubleValue()` is instance method, requires object, can access `value`.
- `getCount()` is static method, can be called without object, can only access `count`.

---

## 3. Key Rules / Tips

1. **Static cannot access instance members directly:**
```java
class Test {
    int x = 5;
    static void method() {
        // System.out.println(x); // ❌ Error
    }
}
```

2. **Instance methods can access both static and instance members:**
```java
void method() {
    System.out.println(x);      // instance
    System.out.println(count);  // static
}
```

3. **Static is shared → memory efficient.**
4. **Instance is unique per object.**

---

## 4. Memory Visualization

```
Class: Calculator
+-----------------+
| static count = 2|
+-----------------+

Object c1:
+--------+
| value=5|
+--------+

Object c2:
+---------+
| value=10|
+---------+
```
- `count` is shared.
- `value` is unique per object.

---

## 5. Summary

- **Instance variables/methods** → belong to object, separate for each object.
- **Static variables/methods** → belong to class, shared across all objects.
- Use static for shared data or utility methods.
- Use instance members for object-specific data and behavior.

This document should give a **complete understanding** of static vs instance members in Java.

