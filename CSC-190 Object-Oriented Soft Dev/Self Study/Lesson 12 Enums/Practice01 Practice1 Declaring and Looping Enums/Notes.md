# Lesson 12: Practice 1: 'Declaring and Looping Enums'

---

## The Situation

An IT help desk ticket has a **priority**. Right now it would be a String like `"high"`, and one typo breaks everything. Replace it with an enum.

---

## Your Task

Create an enum `Priority` with these constants, in this order:

`LOW`, `MEDIUM`, `HIGH`, `URGENT`

Then write a small program that does the following:

- **Loop** through every priority and print its position and name
- **Convert** the Strings below into priorities with `valueOf()`
    - Make the conversion case-insensitive by changing the text to uppercase first
    - If the text doesn't match any priority, catch the exception and print an invalid message instead of crashing
- **Compare** `HIGH` and `LOW` with `compareTo()` and print the result
- Write a method `isEscalated(Priority p)` that returns `true` for `HIGH` and `URGENT`, and `false` otherwise

---

## In Your `main`

- Loop through all priorities and print each one as `position: NAME`
- Convert these three Strings and print the result of each: `"HIGH"`, `"urgent"`, `"critical"`
- Print the result of `HIGH.compareTo(LOW)`
- Print `isEscalated()` for `LOW` and for `HIGH`

**Expected output** (your formatting is your call, but values must match):
```
0: LOW
1: MEDIUM
2: HIGH
3: URGENT
HIGH -> HIGH
urgent -> URGENT
critical -> Invalid priority
HIGH vs LOW: 2
LOW escalated: false
HIGH escalated: true
```

---

## Pass Criteria

- The code compiles and runs with the output above
- `Priority` is an enum, not Strings or ints
- Invalid text is handled with `try-catch`, with no crash

---

## My Notes

*(Write anything you want to remember about this practice here)*

- Creating Enum Constants automatically assign them a value starting at 0
  - Creating a custom value to an enum would look like this `MONDAY(1)` where the parenthesis is the numerical value of the constant