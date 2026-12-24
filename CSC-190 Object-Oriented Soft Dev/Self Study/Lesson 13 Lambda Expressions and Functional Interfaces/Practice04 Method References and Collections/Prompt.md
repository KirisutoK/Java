# Lesson 13: Practice 4: 'Method References and Collections'

---

## The Situation

The help desk exported a list of technician names, and it's messy: extra spaces, empty entries, and lowercase. You'll clean it with collection methods that take lambdas. Wherever a lambda only calls one existing method, you'll write a **method reference** (`::`) instead.

**Imports:**
```java
import java.util.*;
import java.util.function.*;
```

**Rule for this practice:** in Steps 2, 3, 4, 5, 6, 7 and 8, use a **method reference**, not a lambda. Steps 9 and 10 use lambdas.

---

## Step 1: The unmodifiable-list trap

```java
List<String> fixed = List.of("a", "b");
```

Call `fixed.removeIf(...)` with any lambda inside a `try-catch`. Catch `UnsupportedOperationException` and print:

```
Cannot modify: UnsupportedOperationException
```

💡 `e.getClass().getSimpleName()` gives you the exception's name. `List.of` lists can't be changed, which is why the next step wraps one in `new ArrayList<>(...)`.

## Step 2: Trim every name

Create the real list:
```java
List<String> names = new ArrayList<>(List.of(" alex", "maria ", "", "leo", "  ", "priya"));
```

Use `names.replaceAll(...)` with a method reference to `trim`, then **print** the list.

## Step 3: Remove the empty entries

Use `names.removeIf(...)` with a method reference to `isEmpty`, then **print** the list.

## Step 4: Uppercase every name

Use `names.replaceAll(...)` with a method reference to `toUpperCase`. Don't print yet.

## Step 5: Print each name

Use `names.forEach(...)` with a method reference that prints each name on its own line.

## Step 6: A `Function` from a method reference

Create `Function<String, Integer> length` as a method reference to `String`'s `length` method.

**Print:** `length.apply("PRIYA")`

## Step 7: A static method reference

```java
List<String> ids = List.of("101", "205", "42");
```

Create `Function<String, Integer> parse` as a method reference to `Integer.parseInt`. Use a regular `for` loop and `parse` to add up all three ids.

**Print:** the total

## Step 8: A constructor reference

Create `Supplier<List<String>> listMaker` as a constructor reference to `ArrayList`. Call `listMaker.get()` to make a new empty list called `longNames`.

## Step 9: Fill it with `forEach` (lambda)

Use `names.forEach(...)` with a **lambda** that adds a name to `longNames` only if it's **longer than 3 characters**.

**Print:** `longNames`

💡 `longNames` is captured by the lambda. That's allowed: you're adding to the list, not reassigning the variable.

## Step 10: `Map.forEach` (lambda)

```java
Map<String, Integer> ticketCounts = new LinkedHashMap<>();
ticketCounts.put("ALEX", 3);
ticketCounts.put("MARIA", 5);
ticketCounts.put("LEO", 1);
```

Use `ticketCounts.forEach(...)` with a **two-parameter lambda** that prints each entry as `NAME: <count> tickets`.

---

## Expected Output

```
Cannot modify: UnsupportedOperationException
[alex, maria, , leo, , priya]
[alex, maria, leo, priya]
ALEX
MARIA
LEO
PRIYA
5
348
[ALEX, MARIA, PRIYA]
ALEX: 3 tickets
MARIA: 5 tickets
LEO: 1 tickets
```

In Step 2's line, the two empty entries show up as blank spots between the commas. They're empty Strings, and Step 3 removes them.

---

## Pass Criteria

- The code compiles and runs with the output above, in this order
- Steps 2 to 8 use method references, and Steps 9 and 10 use lambdas
- Step 1 catches the exception instead of crashing

---

## My Notes

*(Write anything you want to remember about this practice here. Try listing the four kinds of method reference with one example each.)*