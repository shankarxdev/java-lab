# Java Encapsulation – Complete Guide 

This document is a **complete guide to Java Encapsulation** for learning, notes, and practice.

---

## 1. What is Encapsulation?
Encapsulation is the **process of wrapping data (variables) and methods into a single class** and **hiding the internal implementation** from outside access.

**Key Points:**

- Protects data from unauthorized access
- Controls how data is accessed or modified
- Maintains class boundaries and improves maintainability

```java
class Person {
    private String name;
    private int age;

    // Getter
    public String getName() {
        return name;
    }

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age > 0) { // validation
            this.age = age;
        }
    }
}
```

---

## 2. Why Encapsulation is Important

### Benefits:

- **Data Hiding:** Sensitive fields are protected using `private`
- **Controlled Access:** Getters and setters allow validation
- **Maintainability:** Internal changes do not affect outside code
- **Loose Coupling:** Classes interact via methods, not direct field access
- **Reusability:** Proper encapsulation improves modularity

---

## 3. How to Achieve Encapsulation in Java

1. **Declare variables as `private`**
2. **Provide public getters and setters**
3. **Optionally, make the class `final`** to prevent subclass modification
4. **Use immutable objects** for absolute data security

### Example
```java
final class BankAccount {
    private double balance;

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if(amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if(amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}
```

---

## 4. Immutable Classes (Strong Encapsulation)

Immutable classes are a **special case of encapsulation** where the object's state cannot be changed once created.

**Rules:**

- Declare class as `final`
- Make all fields `private` and `final`
- Provide no setters
- Initialize all fields via constructor only
- If fields are objects, return copies (deep copy) in getters

### Example
```java
final class Student {
    private final String name;
    private final int rollNumber;

    public Student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    public String getName() {
        return name;
    }

    public int getRollNumber() {
        return rollNumber;
    }
}
```

---

## 5. Encapsulation vs Abstraction

| Feature | Encapsulation                    | Abstraction                   |
|---------|----------------------------------|-------------------------------|
| Purpose | Hide internal data               | Hide implementation details   |
| How     | Private fields + getters/setters | Abstract classes / interfaces |
| Scope   | Class-level                      | Class-level / System-level    |
| Focus   | Control data access              | Define what a class does      |

---

## 6. Best Practices for Encapsulation

- Always declare fields **private**
- Provide **controlled access** via getters and setters
- Use **validation** inside setters
- Prefer **immutable objects** for data safety
- Avoid exposing **internal references** directly (return copies for objects)
- Keep **class responsibilities clear and focused**

---

## 7. Interview-Level Notes

- Encapsulation is the **first step in secure OOP design**
- Immutable classes are the **strongest form** of encapsulation
- Helps in achieving **loose coupling**
- Commonly asked in **Java interviews** with examples of getters/setters and immutability

---

## 8. Summary

- Encapsulation **protects data and controls access**
- Achieved using **private fields and public getters/setters**
- Validation in setters ensures **data integrity**
- Immutable classes are **fully encapsulated objects**
- Strong encapsulation leads to **maintainable, reusable, and secure code**

