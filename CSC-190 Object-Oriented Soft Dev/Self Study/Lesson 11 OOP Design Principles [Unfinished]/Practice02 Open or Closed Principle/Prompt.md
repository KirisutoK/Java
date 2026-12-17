# Lesson 11: Practice 2: 'Open/Closed Principle'

---

## Quick Introduction

**Open/Closed Principle (OCP)**
- Code should be **open for extension** (you can add new behavior)
- Code should be **closed for modification** (you don't edit code that already works)

**The warning sign:** a long `if / else if` chain that checks a "type" and must be edited every time a new type is added.

**The fix:** put the behavior behind an **interface**. Each type becomes its own class. A new type means a new class, and nothing else is touched.

---

## The Situation

This `DiscountCalculator` works, but every new customer type forces you to **edit this class**. Each edit risks breaking the types that already worked.

```java
public class DiscountCalculator {
    public double calculate(String customerType, double price) {
        if (customerType.equals("regular")) {
            return price;
        } else if (customerType.equals("student")) {
            return price * 0.90;   // 10% off
        } else if (customerType.equals("senior")) {
            return price * 0.80;   // 20% off
        }
        return price;
    }
}
```

---

## Your Task

**Part A: Refactor**

Redesign it so that `DiscountCalculator` never needs to change again.

- Create an **interface** that represents a discount
- Create one class **per customer type**: Regular (no discount), Student (10% off), Senior (20% off)
- `DiscountCalculator` should work with the **interface**, not with Strings or specific types

**Part B: Extend (the real test)**

After Part A works, add two new customer types:

- **Military:** 25% off
- **Employee:** 50% off

**The rule:** to add these two types, you may only **create new files** and add lines in `main`.

These files must stay **untouched** during Part B:
- Your interface
- `DiscountCalculator`
- Your Regular, Student and Senior classes

If you have to edit any of them to add Military or Employee, the design is not open/closed yet. Go back to Part A and fix the design.

---

## In Your `main`

- Use a price of `200.0`
- **Print** the discounted price for all five customer types

**Expected values** (your label and formatting are your call):
```
Regular: 200.0
Student: 180.0
Senior: 160.0
Military: 150.0
Employee: 100.0
```

---

## Pass Criteria

- The code compiles and runs with the values above
- `DiscountCalculator` has no `if / else if` chain and no customer type names inside it
- Military and Employee were added by creating new classes only

---

## My Notes

- Interfaces can be used as a way to clean code and chain of conditions