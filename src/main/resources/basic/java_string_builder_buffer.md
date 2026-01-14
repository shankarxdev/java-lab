# Java Strings – Complete Guide

This document is a **complete guide to Java Strings, StringBuilder, and StringBuffer** for learning, notes, and practice.

---

## 1. String
- **Immutable**: Once created, the value cannot be changed.
- Every modification creates a **new String object**.
- **Thread-safe** by nature (immutable).
- Suitable for **few modifications**.

### Example
```java
String s1 = "Hello";
String s2 = s1 + " World"; // new object created
System.out.println(s1); // Hello
System.out.println(s2); // Hello World
```

**Key Points:**
- String pool stores **unique string literals**.
- `==` checks **reference equality** (whether both variables point to the same object in memory).
- `equals()` checks **content equality** (whether the actual characters are the same).
- Common methods: `length()`, `charAt()`, `substring()`, `equals()`, `compareTo()`, `trim()`, `replace()`.

---

## 2. StringBuilder
- **Mutable**: Can be modified without creating new objects.
- **Not thread-safe** → faster in single-threaded programs.
- Suitable for **frequent modifications**, loops, or concatenations.

### Example
```java
StringBuilder sb = new StringBuilder("Hello");
sb.append(" World");
System.out.println(sb); // Hello World

sb.insert(5, ",");
System.out.println(sb); // Hello, World

sb.reverse();
System.out.println(sb); // dlroW ,olleH
```

**Key Points:**
- Common methods: `append()`, `insert()`, `delete()`, `deleteCharAt()`, `reverse()`, `replace()`, `capacity()`.
- Better performance than String for **heavy modifications**.

---

## 3. StringBuffer
- **Mutable**, like StringBuilder.
- **Thread-safe**: All methods are synchronized.
- Slightly **slower** than StringBuilder due to synchronization.
- Suitable for **multi-threaded environments**.

### Example
```java
StringBuffer sbf = new StringBuffer("Hello");
sbf.append(" World");
System.out.println(sbf); // Hello World

sbf.reverse();
System.out.println(sbf); // dlroW olleH
```

**Key Points:**
- Common methods are the same as StringBuilder.
- Use when multiple threads **share and modify** the same string object.

---

## 4. Comparison Table
| Feature       | String                                                     | StringBuilder                                                 | StringBuffer                             |
|---------------|------------------------------------------------------------|---------------------------------------------------------------|------------------------------------------|
| Mutability    | Immutable                                                  | Mutable                                                       | Mutable                                  |
| Thread Safety | Yes                                                        | No                                                            | Yes                                      |
| Performance   | Slow for multiple modifications                            | Fast (single-threaded)                                        | Slower than StringBuilder (synchronized) |
| Usage         | Few modifications                                          | Frequent modifications (single-threaded)                      | Frequent modifications (multi-threaded)  |
| Methods       | Basic: length(), charAt(), substring(), concat(), equals() | Extensive: append(), insert(), delete(), reverse(), replace() | Same as StringBuilder                    |
| Memory        | String pool, literal reuse                                 | Heap, dynamic buffer                                          | Heap, dynamic buffer                     |

---

## 5. Key Developer Notes
- **String**: Use when value **rarely changes**. Avoid heavy concatenation in loops.
- **StringBuilder**: Use in **loops or frequent modifications** for performance.
- **StringBuffer**: Use in **multi-threaded scenarios** where thread safety is required.
- **Conversion**: `String` ↔ `StringBuilder/StringBuffer`
```java
String str = "Hello";
StringBuilder sb = new StringBuilder(str);
String newStr = sb.toString();
```
- **Capacity vs Length**:
```java
StringBuilder sb = new StringBuilder();
sb.append("Hello");
System.out.println(sb.length());   // 5
System.out.println(sb.capacity()); // 16 (default + growth)
```
- StringBuilder/StringBuffer **expand automatically** if capacity exceeded.
- Avoid `+` in loops for Strings, prefer **StringBuilder** for performance.

---

## 6. Summary
- **String** → Immutable, thread-safe, suitable for fixed or rarely changing data.
- **StringBuilder** → Mutable, fast, single-threaded modifications.
- **StringBuffer** → Mutable, synchronized, multi-threaded modifications.
- **Choose the right type** based on **immutability needs, thread safety, and performance**.

