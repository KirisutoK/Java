# Lesson 11: Practice 3: 'Liskov Substitution Principle'

---

## Quick Introduction

**Liskov Substitution Principle (LSP)**
- If `B extends A`, then anywhere your code uses an `A`, you must be able to hand it a `B` and **everything still behaves correctly**
- A subclass is not just "has the same methods." It must **keep the promises** its parent makes

**A parent's contract is more than method signatures.** It also includes what the methods *do*. If a subclass changes that behavior in a way the caller doesn't expect, LSP is broken, even if the code compiles.

**The warning signs:**
- A subclass overrides a method to throw an exception the parent never throws
- A subclass overrides a method so it does something surprising or different
- You find yourself writing `if (x instanceof SubClass)` to handle it specially

---

## The Situation

Mathematically, a square is a rectangle. So it feels natural to write `Square extends Rectangle`. Here is that design:

```java
public class Rectangle {
    protected double width;
    protected double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }
}
```

```java
public class Square extends Rectangle {
    public Square(double side) {
        super(side, side);
    }

    @Override
    public void setWidth(double width) {
        this.width = width;
        this.height = width;   // a square must stay square
    }

    @Override
    public void setHeight(double height) {
        this.width = height;   // a square must stay square
        this.height = height;
    }
}
```

And a method that uses a `Rectangle`:

```java
public static void stretch(Rectangle r) {
    r.setWidth(5);
    r.setHeight(4);
    System.out.println("Expected: 20.0, Actual: " + r.getArea());
}
```

---

## Your Task

**Part A: Prove the problem**

- Copy the three pieces above into a folder named `Broken`
- In `main`, call `stretch()` once with a `Rectangle` and once with a `Square`
- **Print** both results and look at them

**Expected output for Part A:**
```
Expected: 20.0, Actual: 20.0
Expected: 20.0, Actual: 16.0
```

The `Square` cannot be used wherever a `Rectangle` is expected. That is an LSP violation.

**Part B: Fix the design**

Put your fixed version in a separate folder named `Fixed`.

- Redesign the classes so **no subclass breaks its parent's behavior**
- How you do it is your call. Think about whether `Square` should really inherit from `Rectangle`, and what the two actually have in common
- `stretch()` must only accept something where setting width and height independently makes sense
- `Square` should still be able to report its area

**Rules:**
- Write a method that accepts the common type and **prints the area**, and call it with both a rectangle and a square
- Try passing a `Square` to `stretch()`. It should be impossible, so the compiler should reject it. Once you've confirmed that, comment that line out and leave a note on why

---

## In Your `main` (Part B)

- Create a rectangle, call `stretch()` on it, and **print** its area
- Create a square with side `5` and **print** its area
- Put both in one collection (array or list) of the common type and **print** every area in a loop

**Expected values** (your labels and formatting are your call):
```
Rectangle after stretch: 20.0
Square: 25.0
All shapes:
20.0
25.0
```

---

## Pass Criteria

- Part A reproduces the broken output above
- Part B compiles and runs with the values above
- No subclass in the fixed version overrides a method to change what the parent promises
- `stretch()` can not receive a `Square`

---

## My Notes

*(Write anything you want to remember about this practice here)*