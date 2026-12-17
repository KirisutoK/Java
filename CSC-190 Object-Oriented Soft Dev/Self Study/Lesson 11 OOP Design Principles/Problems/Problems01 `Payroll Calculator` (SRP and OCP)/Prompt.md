# Lesson 11: Problems 1: 'Payroll Calculator'

---

## Principles in This Problem

- **SRP:** each class does one job
- **OCP:** a new employee type is added without editing existing code

---

## The Situation

A small company pays three kinds of employees, and each one is paid differently. A new kind of employee will be added later, and the existing payroll code must not change when that happens.

**Pay rules:**

| Type | How gross pay is calculated |
|------|-----------------------------|
| **Salaried** | A fixed monthly salary |
| **Hourly** | `rate x hours` for the first 40 hours. Every hour **above 40** is paid at **1.5x the rate** |
| **Commission** | A base of `500.0` plus **10% of sales** |

---

## Your Task

**Part A: Build it**

Design the program from scratch. The structure is your call, but these jobs must be separated:

- **Employee types:** each type calculates its own gross pay
- **Payroll total:** something that works with a collection of employees and adds up the total
- **Payslip output:** something that only prints. It does not calculate anything

**Design rules:**
- No `if / else if` on a type name anywhere
- No `instanceof` anywhere
- The code that totals the payroll and the code that prints must work with any employee type, including ones that don't exist yet
- Employee classes do not print anything

**Part B: Add a new type (the real test)**

After Part A works, add an **Intern**, paid a flat stipend.

**The rule:** only create new files and add lines in `main`. Nothing from Part A may be edited.

---

## In Your `main`

Part A employees:
- **Maria**, Salaried, salary `4200.0`
- **James**, Hourly, rate `20.0`, worked `46` hours
- **Priya**, Commission, sales `8000.0`

Print every payslip, then the total payroll.

**Expected output for Part A** (your formatting is your call, but values must match):
```
Maria | Salaried | 4200.0
James | Hourly | 980.0
Priya | Commission | 1300.0
Total payroll: 6480.0
```

Part B employee:
- **Leo**, Intern, stipend `1000.0`

**Expected output after adding Leo:**
```
Maria | Salaried | 4200.0
James | Hourly | 980.0
Priya | Commission | 1300.0
Leo | Intern | 1000.0
Total payroll: 7480.0
```

---

## Pass Criteria

- The code compiles and runs with the values above
- Each employee type calculates its own pay, and no class does more than one job
- No `if / else if` on types and no `instanceof`
- Intern was added by creating new files only

---

## My Notes

*(Write anything you want to remember about this problem here)*