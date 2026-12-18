# Lesson 12: Practice 2: 'Fields, Constructors, and Switch'

---

## The Situation

Help desk priorities aren't just names. Each priority has a **response time** and a **team** that handles it. Ticket statuses also need a message for each stage.

---

## Your Task

**Part A: An enum with data**

Create an enum `Priority` where each constant carries two values:

| Constant | Response time (hours) | Team |
|----------|-----------------------|------|
| `LOW` | `72` | `"Self-Service"` |
| `MEDIUM` | `24` | `"Support Tier 1"` |
| `HIGH` | `8` | `"Support Tier 2"` |
| `URGENT` | `1` | `"On-Call Engineer"` |

- Store the values in **private final fields**, set by a **constructor**, with **getters**
- Write a method `isSlaBreached(Priority p, int hoursWaited)` that returns `true` if `hoursWaited` is **more than** the priority's response time

**Part B: An enum in a switch**

Create an enum `TicketStatus` with `OPEN`, `IN_PROGRESS`, `RESOLVED`, `CLOSED`.

Write a method `describe(TicketStatus s)` that uses a **`switch`** and returns this message for each status:

| Status | Message |
|--------|---------|
| `OPEN` | `Waiting for a technician` |
| `IN_PROGRESS` | `A technician is working on it` |
| `RESOLVED` | `Waiting for user confirmation` |
| `CLOSED` | `Ticket closed` |

Use either the classic `switch` or the arrow form, your choice.

---

## In Your `main`

- Loop through all priorities and print each as `NAME: <hours>h | <team>`
- Loop through all statuses and print each as `NAME: <message>`
- Print `isSlaBreached()` for `URGENT` after `3` hours, and for `LOW` after `3` hours

**Expected output** (your formatting is your call, but values must match):
```
LOW: 72h | Self-Service
MEDIUM: 24h | Support Tier 1
HIGH: 8h | Support Tier 2
URGENT: 1h | On-Call Engineer
OPEN: Waiting for a technician
IN_PROGRESS: A technician is working on it
RESOLVED: Waiting for user confirmation
CLOSED: Ticket closed
URGENT after 3 hours, SLA breached: true
LOW after 3 hours, SLA breached: false
```

---

## Pass Criteria

- The code compiles and runs with the output above
- `Priority` stores its data in private final fields set through a constructor
- `describe()` uses a `switch` on the enum, with no `if / else if` chain

---

## My Notes

*(Write anything you want to remember about this practice here)*