# Lesson 12: Problems 2: 'Valid Ticket History'

**Topic:** Enums, String Parsing

---

A help desk ticket moves through these statuses:

```java
enum Status { OPEN, IN_PROGRESS, RESOLVED, CLOSED }
```

Only these moves are allowed:

| From | Can move to |
|------|-------------|
| `OPEN` | `IN_PROGRESS` |
| `IN_PROGRESS` | `RESOLVED` |
| `RESOLVED` | `CLOSED` or `IN_PROGRESS` (reopened) |
| `CLOSED` | nothing (final) |

You are given a ticket's history as an array of Strings, `events`, in the order they happened. Return the **index of the first invalid event**, or `-1` if the whole history is valid.

An event is invalid if:
- It is the first event and it is not `OPEN`
- It is not an allowed move from the previous status
- It is not a status at all

Matching is **case-insensitive** (`"open"`, `"Open"`, and `"OPEN"` are all `OPEN`).

```java
public static int firstInvalid(String[] events)
```

---

### Example 1

```
Input:  events = ["OPEN", "IN_PROGRESS", "RESOLVED", "CLOSED"]
Output: -1
```
**Explanation:** Every move is allowed.

### Example 2

```
Input:  events = ["OPEN", "RESOLVED"]
Output: 1
```
**Explanation:** `OPEN` can't go straight to `RESOLVED`.

### Example 3

```
Input:  events = ["OPEN", "IN_PROGRESS", "RESOLVED", "IN_PROGRESS", "RESOLVED", "CLOSED"]
Output: -1
```
**Explanation:** The ticket was reopened once (`RESOLVED` to `IN_PROGRESS`), which is allowed.

### Example 4

```
Input:  events = ["open", "in_progress", "Closed"]
Output: 2
```
**Explanation:** The case doesn't matter, but `IN_PROGRESS` can't go straight to `CLOSED`.

### Example 5

```
Input:  events = ["OPEN", "IN_PROGRESS", "DONE"]
Output: 2
```
**Explanation:** `"DONE"` is not a status.

### Example 6

```
Input:  events = ["IN_PROGRESS"]
Output: 0
```
**Explanation:** A history must start with `OPEN`.

### Example 7

```
Input:  events = ["OPEN", "IN_PROGRESS", "RESOLVED", "CLOSED", "OPEN"]
Output: 4
```
**Explanation:** `CLOSED` is final, so nothing can come after it.

---

### Constraints

- `1 <= events.length <= 10^4`
- `1 <= events[i].length() <= 20`
- `events[i]` contains only letters and underscores

---

### Follow-up

Can you put the "allowed moves" rule **inside the `Status` enum**, so that `firstInvalid` has no `if / else if` chain or `switch` on the statuses?

---

## Testing

Call `firstInvalid` on **all seven** examples in `main` and print each result.

---

## My Notes

*(Write anything you want to remember about this problem here)*