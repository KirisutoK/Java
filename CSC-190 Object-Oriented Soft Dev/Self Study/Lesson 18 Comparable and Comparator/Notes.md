# Basic Class (OOP Track)
## Lesson 13: Comparable and Comparator

---

## 1. Why Objects Need Help Sorting

Java can sort numbers and Strings by itself, because it knows what "smaller" means for them.

```java
List<Integer> nums = new ArrayList<>(List.of(5, 1, 3));
Collections.sort(nums);   // [1, 3, 5]
```

For your own classes, Java has no idea. Is one `Student` "smaller" than another by name? By GPA? By age? You have to tell it, and there are two ways:

| | `Comparable` | `Comparator` |
|---|---|---|
| Package | `java.lang` (no import) | `java.util` |
| Where it lives | **Inside** the class being sorted | **Outside**, in its own class or a lambda |
| Method | `compareTo(T other)` | `compare(T a, T b)` |
| How many orders | **One** (the "natural" order) | **As many as you want** |
| Used by | `Collections.sort(list)` | `list.sort(comparator)` |

The examples below use this class:

```java
public class Student {
    private String name;
    private double gpa;
    private int age;
    // constructor, getName(), getGpa(), getAge()
}
```

With three students: `Maria (3.8, 20)`, `Alex (3.5, 22)`, `Leo (3.8, 19)`.

---

## 2. The Comparison Rule (Negative, Zero, Positive)

Both `compareTo` and `compare` return an `int` that answers "which one goes first?":

| Return value | Meaning |
|---|---|
| **Negative** | The first object comes **before** the second |
| **Zero** | They are equal for sorting purposes |
| **Positive** | The first object comes **after** the second |

Only the **sign** matters. `-1` and `-500` mean the same thing.

```java
"apple".compareTo("banana");   // -1  (apple comes first)
Integer.compare(5, 3);         //  1  (5 comes after 3)
Integer.compare(3, 3);         //  0  (equal)
```

💡 Use the built-in helpers instead of writing the comparison yourself:

| Type | Helper |
|---|---|
| `int` | `Integer.compare(a, b)` |
| `double` | `Double.compare(a, b)` |
| `String`, enums, `LocalDate` | `a.compareTo(b)` |

⚠️ **Don't subtract to compare.** `return a - b;` looks like it works, but it can overflow:
```java
int a = Integer.MIN_VALUE, b = 1;
a - b;                    //  2147483647  (positive, WRONG: a is smaller)
Integer.compare(a, b);    // -1           (correct)
```

---

## 3. Comparable: The Natural Order

Implement `Comparable<T>` **inside** the class to give it one default order.

```java
public class Student implements Comparable<Student> {
    // fields, constructor, getters...

    @Override
    public int compareTo(Student other) {
        return this.name.compareTo(other.name);   // sort by name, A to Z
    }
}
```

```java
Collections.sort(students);
// [Alex(3.5,22), Leo(3.8,19), Maria(3.8,20)]
```

- `Collections.sort(list)` and `Arrays.sort(array)` use `compareTo` automatically
- Without `implements Comparable`, `Collections.sort(students)` **does not compile**
- Pick the order that is the most obvious default for the class

💡 Write `Comparable<Student>`, not just `Comparable`. The `<Student>` makes `compareTo` take a `Student` directly, so no casting is needed.

---

## 4. Comparator: Any Order You Want

A `Comparator<T>` lives **outside** the class. You can write as many as you need, and you can sort classes you didn't write (or can't edit).

### Option A: A separate class

```java
import java.util.Comparator;

public class ByGpa implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        return Double.compare(a.getGpa(), b.getGpa());   // lowest GPA first
    }
}
```

```java
students.sort(new ByGpa());
// [Alex(3.5,22), Leo(3.8,19), Maria(3.8,20)]
```

### Option B: An anonymous class

```java
students.sort(new Comparator<Student>() {
    @Override
    public int compare(Student a, Student b) {
        return Integer.compare(a.getAge(), b.getAge());   // youngest first
    }
});
// [Leo(3.8,19), Maria(3.8,20), Alex(3.5,22)]
```

### Option C: A lambda (shortest)

`Comparator` has only one abstract method, so Java lets you write just the parameters and the body with `->`:

```java
students.sort((a, b) -> Integer.compare(a.getAge(), b.getAge()));
// [Leo(3.8,19), Maria(3.8,20), Alex(3.5,22)]
```

All three options do the same thing. The lambda is what you'll see most in real code (and in Spring).

💡 **Ties keep their order.** Java's sort is *stable*: when `compare` returns `0` (Leo and Maria both have 3.8), they stay in the order they were already in.

---

## 5. Comparator Helper Methods (Java 8+)

Instead of writing `compare` by hand, build comparators from a getter.

`Student::getName` is a **method reference**. It means "call `getName()` on each student", the same as `s -> s.getName()`.

| Method | What it does |
|---|---|
| `Comparator.comparing(Student::getName)` | Sort by a getter (Strings, enums, dates) |
| `Comparator.comparingInt(Student::getAge)` | Sort by an `int` getter |
| `Comparator.comparingDouble(Student::getGpa)` | Sort by a `double` getter |
| `.reversed()` | Flip the order |
| `.thenComparing(...)` | Break ties with a second rule |
| `Comparator.naturalOrder()` | Use the class's `compareTo` |
| `Comparator.reverseOrder()` | Use the class's `compareTo`, flipped |

```java
students.sort(Comparator.comparing(Student::getName));
// [Alex(3.5,22), Leo(3.8,19), Maria(3.8,20)]

students.sort(Comparator.comparingDouble(Student::getGpa).reversed());
// highest GPA first

students.sort(Comparator.comparingDouble(Student::getGpa).reversed()
                        .thenComparing(Student::getName));
// [Leo(3.8,19), Maria(3.8,20), Alex(3.5,22)]
// highest GPA first, and ties (Leo, Maria) sorted by name

students.sort(Comparator.reverseOrder());
// [Maria(3.8,20), Leo(3.8,19), Alex(3.5,22)]   (name, Z to A)
```

Works on arrays too:
```java
String[] fruits = {"pear", "fig", "banana"};
Arrays.sort(fruits, Comparator.comparingInt(String::length));
// [fig, pear, banana]
```

---

## 6. Enums Are Already Comparable

Every enum implements `Comparable` automatically. Its natural order is the **declaration order** (by `ordinal()`).

```java
enum Priority { LOW, MEDIUM, HIGH, URGENT }

Priority.HIGH.compareTo(Priority.LOW);   // 2  (positive: HIGH comes after LOW)

List<Priority> p = new ArrayList<>(List.of(Priority.HIGH, Priority.LOW, Priority.URGENT, Priority.MEDIUM));

Collections.sort(p);                  // [LOW, MEDIUM, HIGH, URGENT]
p.sort(Comparator.reverseOrder());    // [URGENT, HIGH, MEDIUM, LOW]
```

💡 That means a ticket queue sorted "most urgent first" is one line:
```java
tickets.sort(Comparator.comparing(Ticket::getPriority).reversed());
```
That's the same result as your Lesson 12 bucket sort, and it's stable too.

⚠️ You can **not** override `compareTo` in an enum. It is `final`. If you need a different order, use a `Comparator`.

---

## 7. Sorted Collections Use Them Too

Some collections keep their elements sorted all the time:

| Collection | Sorted by |
|---|---|
| `TreeSet<T>` | `compareTo`, or a `Comparator` passed to the constructor |
| `TreeMap<K, V>` | Its **keys**, the same way |
| `PriorityQueue<T>` | Always gives back the smallest element first |

```java
TreeSet<Student> byGpa = new TreeSet<>(new ByGpa());
byGpa.addAll(students);
// [Alex(3.5,22), Maria(3.8,20)]   <-- Leo is GONE
```

⚠️ **A `TreeSet` treats "compare returns 0" as a duplicate.** Leo and Maria have the same GPA, so `ByGpa` says they're equal, and the set keeps only one. A `List` doesn't have this problem. If you use a `TreeSet` or `TreeMap`, add a `.thenComparing(...)` so that two different objects never compare as `0`.

---

## 📋 Quick Reference

| Concept | Key Point |
|---|---|
| Return value | Negative = first goes before, 0 = equal, positive = first goes after |
| Comparing numbers | `Integer.compare` / `Double.compare`, never subtraction |
| `Comparable<T>` | Inside the class, one natural order, `compareTo(T other)` |
| `Comparator<T>` | Outside the class, any number of orders, `compare(T a, T b)` |
| Sorting | `Collections.sort(list)` (natural) / `list.sort(comparator)` |
| Arrays | `Arrays.sort(array)` / `Arrays.sort(array, comparator)` |
| Lambda | `(a, b) -> Integer.compare(a.getAge(), b.getAge())` |
| Helpers | `comparing`, `comparingInt`, `comparingDouble`, `reversed`, `thenComparing` |
| Method reference | `Student::getName` means `s -> s.getName()` |
| Stable sort | Ties keep their existing order |
| Enums | Already `Comparable`, ordered by declaration |
| `TreeSet` / `TreeMap` | Compare result `0` counts as a duplicate |