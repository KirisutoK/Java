# Lesson 12: Final Project: 'Help Desk Ticket System'

**Time:** about 30 to 45 minutes
**Topic:** Enums (everything from this lesson)

---

## The Goal

Build the core model of a help desk: tickets that have a priority, a category, and a status, and that can only change status in allowed ways. You'll reuse these enums later in your Spring project, so build them the way you'd want to keep them.

You can copy and adapt anything from your Practices and Problems.

---

## Requirements

### 1. `Priority` enum
- Each constant has a **response time in hours**: `LOW` 72, `MEDIUM` 24, `HIGH` 8, `URGENT` 1

### 2. `Category` enum
- Each constant has the **team** that handles it: `HARDWARE` Desktop Support, `SOFTWARE` App Support, `NETWORK` Network Team, `ACCOUNT` Identity Team

### 3. `Status` enum
- `OPEN`, `IN_PROGRESS`, `RESOLVED`, `CLOSED`
- The allowed moves live **inside the enum** (as in Problems 2):
    - `OPEN` → `IN_PROGRESS`
    - `IN_PROGRESS` → `RESOLVED`
    - `RESOLVED` → `CLOSED` or `IN_PROGRESS`
    - `CLOSED` → nothing

### 4. `Ticket` class
- Fields: `id`, `title`, `Priority`, `Category`, `Status`
- A new ticket always starts as `OPEN`
- A method to change status that **refuses an invalid move** and reports it. How you report it (return `false`, print a message, or throw an exception) is your call

### 5. In `main`
- Create **at least 4 tickets** with different priorities and categories
- Move some tickets through valid status changes, and try **at least one invalid move** so the refusal shows
- Print every ticket with its priority, hours, team, and current status
- Use an **`EnumMap`** to print how many tickets are in each status

---

## Pass Criteria

- The code compiles and runs
- Priority, category, and status are **enums**, not Strings or ints
- Response hours and team names come from the enums, not hardcoded in `main`
- An invalid status change is refused, and the ticket keeps its old status
- An `EnumMap` is used for the status counts

Everything else (extra features, output format, file layout) is your call.

---

## My Notes

*(Write anything you want to remember about this project here)*