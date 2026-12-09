# Basic Class (OOP Track)
## Lesson 11: OOP Design Principles

---

## 1. What Are Design Principles?

Design principles are **guidelines** for writing code that is easier to read, maintain, extend, and debug. They are not rules enforced by Java — they are professional standards followed by software engineers.

The most important set is called **SOLID**:

| Letter | Principle | One-Line Summary |
|--------|-----------|-----------------|
| **S** | Single Responsibility Principle | A class should do **one thing** |
| **O** | Open/Closed Principle | Open for extension, **closed for modification** |
| **L** | Liskov Substitution Principle | Subclasses must be **substitutable** for their parent |
| **I** | Interface Segregation Principle | Don't force a class to implement methods it **doesn't need** |
| **D** | Dependency Inversion Principle | Depend on **abstractions**, not concrete classes |

You don't have to memorize all five today. The goal is to understand what each one means and *why* it matters.

---

## 2. Single Responsibility Principle (SRP)

> **A class should have only one reason to change.**

This means a class should do **one job** and do it well. If a class is doing multiple unrelated things, split it.

❌ **Bad — one class doing too much:**
```java
public class User {
    String name;
    
    public void saveToFile() { ... }      // file I/O
    public void sendEmail() { ... }       // networking
    public String formatName() { ... }    // display logic
}
```

✅ **Good — each class has one job:**
```java
public class User { String name; }
public class UserFileManager { public void save(User u) { ... } }
public class UserEmailService { public void sendEmail(User u) { ... } }
```

💡 **Why it matters:** When a class does one thing, changing it only affects that one thing. No surprises.

---

## 3. Open/Closed Principle (OCP)

> **A class should be open for extension, but closed for modification.**

You should be able to **add new behavior** without changing existing code. This is usually done through **inheritance or interfaces**.

❌ **Bad — adding a new shape means modifying the class:**
```java
public class AreaCalculator {
    public double calculate(Object shape) {
        if (shape instanceof Circle) { ... }
        else if (shape instanceof Rectangle) { ... }
        // every new shape = more if/else here
    }
}
```

✅ **Good — new shapes just implement the interface:**
```java
public interface Shape {
    double area();
}

public class Circle implements Shape {
    public double area() { return Math.PI * radius * radius; }
}
public class Rectangle implements Shape {
    public double area() { return width * height; }
}

public class AreaCalculator {
    public double calculate(Shape shape) {
        return shape.area(); // never needs to change
    }
}
```

💡 **Why it matters:** You can add new features without touching code that already works.

---

## 4. Liskov Substitution Principle (LSP)

> **Subclasses must be usable wherever their parent class is expected — without breaking the program.**

If `B extends A`, then anywhere you use an `A`, a `B` should work correctly. If substituting a subclass breaks behavior, your inheritance hierarchy is wrong.

❌ **Bad — subclass breaks the contract:**
```java
public class Bird {
    public void fly() { System.out.println("Flying"); }
}
public class Penguin extends Bird {
    public void fly() { throw new UnsupportedOperationException("Can't fly!"); }
}

// This breaks:
Bird b = new Penguin();
b.fly(); // throws an exception — LSP violated
```

✅ **Good — fix the hierarchy:**
```java
public abstract class Bird { }
public interface Flyable { void fly(); }

public class Sparrow extends Bird implements Flyable {
    public void fly() { System.out.println("Flying"); }
}
public class Penguin extends Bird { } // doesn't implement Flyable
```

💡 **Why it matters:** Polymorphism only works safely if subclasses actually honor their parent's behavior.

---

## 5. Interface Segregation Principle (ISP)

> **Don't force a class to implement methods it doesn't need.**

A large interface that does too many things should be split into smaller, focused interfaces.

❌ **Bad — one giant interface:**
```java
public interface Worker {
    void work();
    void eat();
    void sleep();
}

public class Robot implements Worker {
    public void work() { ... }
    public void eat() { } // robots don't eat — forced to implement anyway
    public void sleep() { } // robots don't sleep either
}
```

✅ **Good — split into focused interfaces:**
```java
public interface Workable { void work(); }
public interface Eatable  { void eat(); }
public interface Sleepable { void sleep(); }

public class Human implements Workable, Eatable, Sleepable { ... }
public class Robot implements Workable { ... } // only what it needs
```

💡 **Why it matters:** Classes only implement what's relevant to them. No dead code, no forced stubs.

---

## 6. Dependency Inversion Principle (DIP)

> **Depend on abstractions (interfaces/abstract classes), not on concrete implementations.**

High-level classes should not know about the details of low-level classes. Both should talk through an interface.

❌ **Bad — high-level class depends on a specific implementation:**
```java
public class EmailService {
    public void send(String msg) { System.out.println("Email: " + msg); }
}
public class Notification {
    private EmailService emailService = new EmailService(); // locked in
    public void notify(String msg) { emailService.send(msg); }
}
```

✅ **Good — depends on an interface:**
```java
public interface MessageSender {
    void send(String msg);
}
public class EmailSender implements MessageSender {
    public void send(String msg) { System.out.println("Email: " + msg); }
}
public class SmsSender implements MessageSender {
    public void send(String msg) { System.out.println("SMS: " + msg); }
}

public class Notification {
    private MessageSender sender;
    public Notification(MessageSender sender) { this.sender = sender; }
    public void notify(String msg) { sender.send(msg); }
}

// Usage:
Notification n = new Notification(new EmailSender());
Notification n2 = new Notification(new SmsSender());
```

💡 **Why it matters:** You can swap implementations without touching `Notification`. Makes code testable and flexible.

---

## 7. Cohesion and Coupling

Two additional concepts that go hand-in-hand with SOLID:

### Cohesion
How **related** everything inside a class is to each other.

- **High cohesion** ✅ — all methods and fields serve the same purpose
- **Low cohesion** ❌ — the class is a dumping ground of unrelated things

> `SubscriptionData` stores subscription info. All its fields and methods are about one subscription. That's high cohesion.

### Coupling
How **dependent** classes are on each other.

- **Loose coupling** ✅ — classes interact through interfaces; changes in one don't break the other
- **Tight coupling** ❌ — classes know too much about each other's internals

> `Notification` depending on `MessageSender` (interface) instead of `EmailService` (concrete class) = loose coupling.

---

## 📋 Quick Reference

| Concept | Goal | Keyword |
|---------|------|---------|
| SRP | One job per class | Responsibility |
| OCP | Add without modifying | Extension |
| LSP | Subclasses must honor parent | Substitution |
| ISP | Small focused interfaces | Segregation |
| DIP | Depend on abstractions | Inversion |
| High Cohesion | Related things stay together | Focus |
| Loose Coupling | Classes don't over-depend | Independence |