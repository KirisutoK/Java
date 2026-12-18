# Lesson 12: Practice 3: 'Per-Constant Methods and EnumMap'

---

## Part A: A Different Rule for Each Constant

On the help desk, each role has its own rule for who may close a ticket.

### Step 1: Create `Role.java`

Create an enum `Role` with three constants: `STUDENT`, `TECHNICIAN`, `ADMIN`.

### Step 2: Add an abstract method

Inside `Role`, below the constants, declare this method:

```java
public abstract boolean canClose(boolean ownTicket, boolean resolved);
```

Once this exists, Java will **force every constant** to write its own body for `canClose`. It won't compile until all three have one.

### Step 3: Give each constant its own body

Each constant gets curly braces after its name with its own version of `canClose`. The syntax looks like this (using a made-up example):

```java
public enum Animal {
    DOG { public String sound() { return "Woof"; } },
    CAT { public String sound() { return "Meow"; } };

    public abstract String sound();
}
```

Write the three rules:

| Role | Return `true` when... |
|------|-----------------------|
| `STUDENT` | `ownTicket` is true **and** `resolved` is true |
| `TECHNICIAN` | `resolved` is true |
| `ADMIN` | Always (just `return true;`) |

### Step 4: Test it in `main`

Call `canClose` on each role with these arguments and print the result:

```
Role.STUDENT.canClose(true, true)
Role.STUDENT.canClose(false, true)
Role.TECHNICIAN.canClose(false, true)
Role.TECHNICIAN.canClose(false, false)
Role.ADMIN.canClose(false, false)
```

**Expected output for Part A** (labels are your call):
```
STUDENT (own, resolved): true
STUDENT (not own, resolved): false
TECHNICIAN (not own, resolved): true
TECHNICIAN (not own, not resolved): false
ADMIN (not own, not resolved): true
```

---

## Part B: Counting Tickets with EnumMap and EnumSet

### Step 1: Create `Priority.java`

A simple enum: `LOW`, `MEDIUM`, `HIGH`, `URGENT`. No fields needed.

### Step 2: Make the ticket list in `main`

```java
Priority[] tickets = {
    Priority.HIGH, Priority.LOW, Priority.HIGH, Priority.URGENT,
    Priority.MEDIUM, Priority.HIGH, Priority.LOW
};
```

### Step 3: Create the EnumMap in `main`

```java
EnumMap<Priority, Integer> counts = new EnumMap<>(Priority.class);
```

The key is a priority. The value is how many tickets have that priority.

### Step 4: Count with a loop

Loop through `tickets`. For each priority, add 1 to its count in the map.

⚠️ The first time a priority shows up, it isn't in the map yet. `getOrDefault(p, 0)` returns `0` in that case, so you can add 1 to it safely.

### Step 5: Print the results

- Print the whole map with `System.out.println(counts);`
- Print the count for `HIGH` with `counts.get(Priority.HIGH)`

### Step 6: Create the EnumSet

```java
EnumSet<Priority> escalated = EnumSet.of(Priority.HIGH, Priority.URGENT);
```

- Print the set
- Print `escalated.contains(Priority.LOW)`

**Expected output for Part B** (labels are your call):
```
{LOW=2, MEDIUM=1, HIGH=3, URGENT=1}
HIGH tickets: 3
Escalated: [HIGH, URGENT]
LOW escalated: false
```

Notice the map prints `LOW, MEDIUM, HIGH, URGENT` (declaration order), even though `HIGH` was added first. That's how `EnumMap` works.

---

## Imports

```java
import java.util.EnumMap;
import java.util.EnumSet;
```

---

## Pass Criteria

- The code compiles and runs with the output above
- Each `Role` constant has its own `canClose` body (no `if / else if` or `switch` on the role)
- The counts are in an `EnumMap` and the escalated priorities in an `EnumSet`

---

## My Notes

*(Write anything you want to remember about this practice here)*