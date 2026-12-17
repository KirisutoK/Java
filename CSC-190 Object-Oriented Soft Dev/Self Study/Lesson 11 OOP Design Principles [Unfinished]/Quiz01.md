# 📝 Lesson 11 Quiz — OOP Design Principles

---

## 📌 Instructions
- Read each question carefully
- Choose the **best answer** from the options provided
- Fill in your answers in the **My Answers** section at the bottom

---

## ❓ Questions

---

### Question 1
Which principle says a class should have only **one reason to change**?

- A) Open/Closed Principle
- B) Dependency Inversion Principle
- C) Single Responsibility Principle
- D) Liskov Substitution Principle

---

### Question 2
Which of these is the clearest warning sign of an **Open/Closed Principle** violation?

- A) An `if / else if` chain on a type that must be edited every time a new type is added
- B) A class that implements two interfaces
- C) A class with private fields and public getters
- D) A method that returns a value

---

### Question 3
What does the **Liskov Substitution Principle** require of a subclass?

- A) It must override every method of its parent
- B) It must have the same fields as its parent
- C) It must be declared `final`
- D) It must be usable anywhere its parent is expected, without breaking the program

---

### Question 4
Look at this code:

```java
public class Bird {
    public void fly() { System.out.println("Flying"); }
}

public class Ostrich extends Bird {
    @Override
    public void fly() { throw new UnsupportedOperationException("Can't fly!"); }
}

Bird b = new Ostrich();
b.fly();
```

Which principle does this violate, and why?

- A) SRP, because `Ostrich` does more than one job
- B) LSP, because an `Ostrich` can't be used where a `Bird` is expected without breaking the program
- C) ISP, because `Bird` has too many methods
- D) DIP, because `Ostrich` depends on a concrete class

---

### Question 5
Which statement best describes the **Interface Segregation Principle**?

- A) Many small interfaces are better than one large one that forces classes to implement methods they don't need
- B) Every class should implement exactly one interface
- C) Interfaces should always be replaced by abstract classes
- D) An interface should never contain more than one method

---

### Question 6
Look at this code:

```java
public interface Worker {
    void work();
    void eat();
    void sleep();
}

public class Robot implements Worker {
    public void work() { System.out.println("Working"); }
    public void eat() { }
    public void sleep() { }
}
```

What is the best fix?

- A) Make `Robot` abstract
- B) Delete `eat()` and `sleep()` from `Worker` so that no class has them
- C) Split `Worker` into smaller interfaces and have `Robot` implement only the one it needs
- D) Make `Robot` extend a `Human` class

---

### Question 7
Which statement correctly describes the **Dependency Inversion Principle**?

- A) High-level classes should depend on concrete classes so they know exactly what they use
- B) High-level classes and low-level classes should both depend on abstractions
- C) High-level classes should only call static methods
- D) Low-level classes should depend on high-level classes

---

### Question 8
Look at this code:

```java
public class Notification {
    private EmailService emailService = new EmailService();

    public void notify(String msg) {
        emailService.send(msg);
    }
}
```

Why does this violate the **Dependency Inversion Principle**?

- A) The `notify` method is public
- B) The `emailService` field is private
- C) `EmailService` has a `send` method
- D) `Notification` creates a concrete `EmailService` itself, so it is locked to it

---

### Question 9
What does **constructor injection** mean?

- A) The class creates its own dependency with `new` inside its constructor
- B) The constructor is declared `static`
- C) The dependency is passed in from outside through the constructor
- D) The class has no constructor and uses setters instead

---

### Question 10
A class contains methods that save files, send emails, and format names. What does this class have?

- A) Low cohesion
- B) High cohesion
- C) Loose coupling
- D) Perfect adherence to SRP

---

## ✏️ My Answers

| Question | My Answer |
|----------|-----------|
| 1        | C         |            
| 2        | A         |            
| 3        | D         |
| 4        | B         |            
| 5        | A         |             
| 6        | C         |             
| 7        | D         |             
| 8        | D         |             
| 9        | C         |             
| 10       | B         |             

---

## ✅ Correct Answers
*(Fill this in after receiving feedback from Professor Claude)*

| Question | Correct Answer | Explanation |
|----------|----------------|-------------|
| 1        | C              |          	Single Responsibility: one reason to change   |
| 2        | A              |        	An if/else chain on a type must be edited for every new type     |
| 3        | D              |         A subclass must work anywhere its parent is expected    |
| 4        | B              |    	Ostrich breaks Bird's fly() promise, so it isn't substitutable         |
| 5        | A              |    Many small interfaces, so no class has methods it doesn't need         |
| 6        | C              |  	Split Worker, so Robot implements only Workable           |
| 7        | B              | Both high-level and low-level classes depend on abstractions            |
| 8        | D              |    Notification creates a concrete EmailService, so it is locked in         |
| 9        | C              |        	The dependency is passed in from outside through the constructor     |
| 10       | A              |     Unrelated jobs (files, email, names) = low cohesion        |