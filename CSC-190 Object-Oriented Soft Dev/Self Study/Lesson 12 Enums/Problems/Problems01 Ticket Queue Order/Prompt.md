# Lesson 12: Problems 1: 'Ticket Queue Order'

**Topic:** Enums, Arrays

---

You are given an enum:

```java
enum Priority { LOW, MEDIUM, HIGH, URGENT }
```

and two arrays of the same length, `ids` and `priorities`, where ticket `ids[i]` has priority `priorities[i]`.

Return an array of the ticket ids in **queue order**:
- Higher priority comes first (`URGENT` > `HIGH` > `MEDIUM` > `LOW`)
- Tickets with the **same** priority keep their original relative order

```java
public static int[] queueOrder(int[] ids, Priority[] priorities)
```

---

### Example 1

```
Input:  ids = [101, 102, 103, 104, 105, 106]
        priorities = [LOW, URGENT, MEDIUM, HIGH, HIGH, URGENT]
Output: [102, 106, 104, 105, 103, 101]
```
**Explanation:** The two URGENT tickets (102, 106) come first in their original order, then the two HIGH (104, 105), then MEDIUM (103), then LOW (101).

### Example 2

```
Input:  ids = [1, 2, 3]
        priorities = [LOW, LOW, LOW]
Output: [1, 2, 3]
```
**Explanation:** All tickets share one priority, so the original order is kept.

### Example 3

```
Input:  ids = [7]
        priorities = [URGENT]
Output: [7]
```

### Example 4

```
Input:  ids = [5, 9, 2, 8]
        priorities = [MEDIUM, LOW, URGENT, MEDIUM]
Output: [2, 5, 8, 9]
```

---

### Constraints

- `1 <= ids.length <= 10^4`
- `priorities.length == ids.length`
- All values in `ids` are unique
- Every `priorities[i]` is a valid `Priority` (never `null`)

---

### Follow-up

The number of priorities is fixed at 4. Can you solve it in **O(n)** time, without a general-purpose sort?

---

## Testing

Call `queueOrder` on all four examples in `main` and print each result with `Arrays.toString()`.

---

## My Notes

*(Write anything you want to remember about this problem here)*