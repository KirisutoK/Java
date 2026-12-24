# Lesson 13: Practice 3: 'Built-in Functional Interfaces'

---

## The Situation

In Practices 1 and 2 you wrote your own interface, `TextFormatter`. Java already ships the common shapes in `java.util.function`, so you rarely need your own. This practice uses them on help desk ticket titles.

**Everything in this practice is a lambda.** No anonymous classes.

**Imports:**
```java
import java.util.List;
import java.util.function.*;
```

**Start `main` with this list** and use it for every step:
```java
List<String> titles = List.of(
    "URGENT: server down",
    "Printer jammed",
    "Cannot log in to portal",
    "Urgent: Wi-Fi outage in library"
);
```

---

## Step 1: `Predicate` (value in, `boolean` out)

Create `Predicate<String> isUrgent` that returns `true` if the title contains the word `urgent`, **ignoring case**.

**Print:** `isUrgent.test(...)` for `titles.get(0)`, then for `titles.get(1)`.

## Step 2: `Function` (value in, value out)

Create `Function<String, Integer> wordCount` that returns how many words a title has.

💡 Splitting on spaces (Lesson 1) gives you an array of words.

**Print:** `wordCount.apply(titles.get(2))`

## Step 3: `Consumer` (value in, nothing out)

Create `Consumer<String> logger` that prints the title with `[LOG] ` in front of it.

**Call:** `logger.accept(titles.get(1))`. Don't wrap it in `System.out.println`, since the consumer prints by itself.

## Step 4: `Supplier` (nothing in, value out)

Create `Supplier<String> defaultTitle` that returns `"Untitled Ticket"`.

**Print:** `defaultTitle.get()`

## Step 5: `BiFunction` (two values in, value out)

Create `BiFunction<Integer, String, String> label` that takes an id and a title and returns `#<id> <title>`, for example `#101 URGENT: server down`.

**Print:** `label.apply(101, titles.get(0))`

## Step 6: Combine them

Create `Predicate<String> isLong` that returns `true` if the title is **longer than 20 characters**.

**Print, in this order:**
- `isUrgent.and(isLong).test(titles.get(0))`
- `isUrgent.and(isLong).test(titles.get(3))`
- `isUrgent.negate().test(titles.get(1))`

Then create `Function<String, String> clean` that trims the spaces off both ends of a title.

**Print:** `clean.andThen(...)` with a second lambda that uppercases, applied to `"  printer jammed  "`

## Step 7: A method that takes a `Predicate`

Write this method below `main`:

```java
public static int countMatching(List<String> titles, Predicate<String> rule)
```

It returns how many titles the `rule` says `true` for.

**Print:** `countMatching` three times, with `isUrgent`, then `isUrgent.negate()`, then `isLong`.

---

## Expected Output

```
true
false
5
[LOG] Printer jammed
Untitled Ticket
#101 URGENT: server down
false
true
true
PRINTER JAMMED
2
2
2
```

The first `false` in Step 6 is correct. `"URGENT: server down"` is urgent, but it's only 19 characters, so it isn't long.

---

## Pass Criteria

- The code compiles and runs with the output above, in this order
- Each step uses the interface it names
- `countMatching` works for any `Predicate`, with no specific rule written inside it

---

## My Notes

*(Write anything you want to remember about this practice here. Try writing one line per interface: what goes in, what comes out.)*