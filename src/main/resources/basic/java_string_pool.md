# Java String Pool – Complete Guide

This document is a **complete guide to the Java String Pool** for learning, notes, and practice.

---

## 1. What is the String Pool?

- The **String Pool** (also called **intern pool**) is a special memory area in the Java Heap where **string literals** are stored.
- Purpose: **memory optimization** – avoid creating duplicate string objects.
- Behavior:
  1. If a string literal already exists in the pool → **reuse existing object**.
  2. If not → create a **new object in the pool**.

---

## 2. String Creation and Pool Behavior

### **2.1 String Literal**

```java
String s1 = "Hello";
String s2 = "Hello";
System.out.println(s1 == s2); // true, same reference in pool
```

- Both `s1` and `s2` point to the **same object in the string pool**.

### **2.2 Using **``** Keyword**

```java
String s3 = new String("Hello");
System.out.println(s1 == s3); // false, different objects
System.out.println(s1.equals(s3)); // true, same content
```

- `new` always creates a **new object in heap**, not in the pool.

### **2.3 Using **``** Method**

```java
String s4 = new String("World");
String s5 = s4.intern(); // refers to pool object
String s6 = "World";
System.out.println(s5 == s6); // true
```

- `intern()` ensures the string references the **pooled object** if it exists.

---

## 3. Why String Pool is Important

1. **Memory Efficiency:** Reduces duplicate string objects in memory.
2. **Performance:** Faster comparisons with `==` for pooled strings.
3. **Thread Safety:** Strings in pool are immutable and can be shared safely.

---

## 4. Compile-Time vs Runtime Concatenation

```java
String s7 = "Hello" + "World"; // compile-time concatenation, pooled
String a = "Hello";
String b = "World";
String s8 = a + b; // runtime concatenation, new object in heap
```

- Compile-time concatenation is pooled.
- Runtime concatenation creates **new objects**.
- **Final strings** concatenated with literals are pooled because compiler resolves them at compile-time.

---

## 5. `==` vs `equals()`

| Operator/Method | Checks what?                                | Example                                      |
| --------------- | ------------------------------------------- | -------------------------------------------- |
| `==`            | Reference equality (memory address)         | `"Hello" == "Hello"` → true                  |
| `equals()`      | Content equality (characters inside string) | `"Hello".equals(new String("Hello"))` → true |

**Key Point:** Use `==` for **reference check** and `equals()` for **content check**.

---

## 6. Best Practices

- Prefer **string literals** to leverage pool benefits.
- Use `intern()` for **strings created at runtime** that need to be reused.
- Avoid creating multiple `new String()` objects unnecessarily.
- Use pooled strings for **frequent comparisons** to improve performance.

---

## 7. Summary

- String Pool stores **unique string literals** in Java Heap.
- `new String()` objects are **not pooled**, use `.intern()` to pool them.
- Compile-time string concatenation is pooled; runtime concatenation is not.
- Memory-efficient and supports **faster reference comparison**.
- Essential for **Java developers** to understand for performance and memory optimization.

