# Basic Class (OOP Track)
## Lesson 12: Enums

---

## 1. What Is an Enum?

An **enum** is a special class that represents a **fixed set of named constants**.

Use an enum when a value can only be one of a small, known list: days of the week, order statuses, sizes, directions.

| Approach | Problem |
|---|---|
| `String status = "shiped";` | A typo compiles fine and breaks at runtime |
| `int status = 3;` | Nobody knows what `3` means |
| `Status status = Status.SHIPPED;` | ✅ Only valid values are allowed. The compiler checks it |

💡 An enum gives you **type safety**: a method that takes a `Day` can never receive `"Banana"`.

---

## 2. Declaring and Using an Enum

```java
public enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}
```

```java
Day today = Day.FRIDAY;

System.out.println(today);          // FRIDAY
System.out.println(today == Day.FRIDAY);  // true
```

- Constants are written in `UPPER_CASE` by convention
- Constants are accessed with the enum name: `Day.FRIDAY`
- Compare enums with `==`. There is exactly **one object per constant**, so `==` is safe (and `.equals()` also works)

⚠️ You can **not** create enum objects with `new`. The constants are the only objects that exist.

---

## 3. Built-in Methods

Every enum gets these automatically:

| Method | What it does | Example result |
|---|---|---|
| `values()` | Returns an array of all constants, in declared order | `[MONDAY, TUESDAY, ...]` |
| `valueOf(String)` | Converts a String to the matching constant | `Day.valueOf("MONDAY")` gives `MONDAY` |
| `name()` | The constant's name as a String | `"FRIDAY"` |
| `ordinal()` | The constant's position, starting at **0** | `FRIDAY` gives `4` |
| `toString()` | Same as `name()` by default (can be overridden) | `"FRIDAY"` |
| `compareTo()` | Compares by position in the declaration | `MONDAY.compareTo(WEDNESDAY)` gives `-2` |

**Looping through every constant:**
```java
for (Day d : Day.values()) {
    System.out.print(d + " ");
}
// MONDAY TUESDAY WEDNESDAY THURSDAY FRIDAY SATURDAY SUNDAY
```

**Converting a String safely:**
```java
Day.valueOf("MONDAY");    // works
Day.valueOf("Monday");    // IllegalArgumentException: No enum constant Day.Monday
```

⚠️ `valueOf()` is **case-sensitive** and throws `IllegalArgumentException` if nothing matches. Wrap it in a `try-catch` when the String comes from user input.

💡 Avoid saving `ordinal()` in files or databases. If someone reorders the constants, every saved number changes meaning. Save the `name()` instead.

---

## 4. Enums in a switch

Enums work well with `switch`. Inside the `case`, write the constant **without** the enum name.

**Classic switch:**
```java
static String type(Day d) {
    switch (d) {
        case SATURDAY:
        case SUNDAY:
            return "Weekend";
        default:
            return "Weekday";
    }
}
```

**Switch expression (Java 14+):**
```java
static String type(Day d) {
    return switch (d) {
        case SATURDAY, SUNDAY -> "Weekend";
        default -> "Weekday";
    };
}
```

⚠️ Write `case SATURDAY`, not `case Day.SATURDAY`. The compiler already knows the type from the `switch (d)`.

---

## 5. Enums with Fields and a Constructor

An enum is a class, so each constant can carry its own data.

```java
public enum Size {
    SMALL(2.50),
    MEDIUM(3.50),
    LARGE(4.50);                      // <-- semicolon needed once there is more code below

    private final double price;

    Size(double price) {              // constructor
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}
```

```java
System.out.println(Size.MEDIUM.getPrice());   // 3.5
```

- The values in parentheses are passed to the constructor when the constant is created
- The constructor is **always private**, even if you don't write `private`
- End the list of constants with a **semicolon** when the enum has fields or methods

---

## 6. Enums with Methods

Enums can have ordinary methods. A constant can also give **its own version** of a method.

```java
public enum Operation {
    ADD      { public double apply(double a, double b) { return a + b; } },
    MULTIPLY { public double apply(double a, double b) { return a * b; } };

    public abstract double apply(double a, double b);
}
```

```java
System.out.println(Operation.ADD.apply(2, 3));        // 5.0
System.out.println(Operation.MULTIPLY.apply(2, 3));    // 6.0
```

- The `abstract` method forces **every constant** to provide its own body
- This replaces an `if / else if` chain on a type, in the same way polymorphism does

---

## 7. Enums and Interfaces

An enum can **implement interfaces**, but it can **not extend a class**. Every enum already extends `java.lang.Enum`, and Java allows only one parent class.

```java
interface Describable {
    String describe();
}

public enum Level implements Describable {
    LOW, HIGH;

    public String describe() {
        return "Level: " + name();
    }
}
```

```java
System.out.println(Level.HIGH.describe());   // Level: HIGH
```

---

## 8. EnumMap and EnumSet

Collections built for enums. They are faster and use less memory than `HashMap` and `HashSet` with enum keys, and they keep the constants in **declaration order**.

**EnumMap:**
```java
EnumMap<Day, String> plan = new EnumMap<>(Day.class);
plan.put(Day.WEDNESDAY, "Gym");
plan.put(Day.MONDAY, "Study");

System.out.println(plan);   // {MONDAY=Study, WEDNESDAY=Gym}  (declaration order, not insert order)
```

**EnumSet:**
```java
EnumSet<Day> weekend = EnumSet.of(Day.SATURDAY, Day.SUNDAY);

System.out.println(weekend);                              // [SATURDAY, SUNDAY]
System.out.println(EnumSet.allOf(Day.class).size());      // 7
System.out.println(EnumSet.complementOf(weekend).size()); // 5
```

| EnumSet method | What it creates |
|---|---|
| `EnumSet.of(a, b)` | A set with just those constants |
| `EnumSet.allOf(X.class)` | A set with every constant |
| `EnumSet.noneOf(X.class)` | An empty set |
| `EnumSet.complementOf(set)` | Every constant **not** in the given set |

💡 The constructor `new EnumMap<>(Day.class)` needs the `.class` of the enum so it knows which constants are possible.

---

## 📋 Quick Reference

| Concept | Key Point |
|---|---|
| Enum | A fixed set of named constants (a special class) |
| Declaring | `enum Name { A, B, C }` |
| Creating objects | Not allowed with `new`. The constants are the objects |
| Comparing | Use `==` |
| `values()` | Array of all constants in order |
| `valueOf(String)` | String to constant. Case-sensitive. Throws `IllegalArgumentException` |
| `name()` / `ordinal()` | Constant's name / its position (starts at 0) |
| `switch` | `case SATURDAY`, never `case Day.SATURDAY` |
| Fields and constructor | Constructor is always private. Semicolon after the last constant |
| Abstract method | Every constant must supply its own body |
| Interfaces / inheritance | Can implement interfaces. Can not extend a class |
| `EnumMap` / `EnumSet` | Fast collections for enum keys. Ordered by declaration |