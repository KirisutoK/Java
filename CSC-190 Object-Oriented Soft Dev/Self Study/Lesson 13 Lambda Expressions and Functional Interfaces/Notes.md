# Basic Class (OOP Track)
## Lesson 13: Lambda Expressions and Functional Interfaces

---

## 1. What Is a Lambda?

A **lambda expression** is a short way to write a method with no name and pass it around like a value.

You've already seen the long way to do this: an **anonymous class**.

```java
interface Greeter {
    String greet(String name);
}
```

```java
// Anonymous class (the long way)
Greeter g1 = new Greeter() {
    @Override
    public String greet(String name) {
        return "Hello, " + name;
    }
};

// Lambda (the short way)
Greeter g2 = name -> "Hello, " + name;

System.out.println(g1.greet("Alex"));   // Hello, Alex
System.out.println(g2.greet("Alex"));   // Hello, Alex
```

Both do exactly the same thing. The lambda just drops everything Java can already figure out: `new Greeter()`, `@Override`, `public String greet`, the parameter type, and `return`.

💡 Think of a lambda as **"the body of the one method, and nothing else."**

---

## 2. Functional Interfaces

A lambda can only be used where Java expects a **functional interface**: an interface with **exactly one abstract method**.

```java
@FunctionalInterface
interface MathOp {
    int apply(int a, int b);
}
```

- The one abstract method is what the lambda "becomes"
- `@FunctionalInterface` is optional, but it makes the compiler **reject** the interface if someone adds a second abstract method
- Default and static methods don't count. An interface can have those and still be functional

**Passing behavior into a method:**
```java
static int calculate(int a, int b, MathOp op) {
    return op.apply(a, b);
}

calculate(6, 3, (a, b) -> a + b);   // 9
calculate(6, 3, (a, b) -> a * b);   // 18
calculate(6, 3, (a, b) -> a - b);   // 3
```

`calculate` doesn't know what it's doing until you hand it a lambda. That's the point: you pass **behavior**, not just data.

---

## 3. Lambda Syntax

```
(parameters) -> body
```

| Form | Example | When |
|---|---|---|
| No parameters | `() -> System.out.println("Running!")` | Empty `()` is required |
| One parameter | `n -> n * 2` | Parentheses are optional |
| Several parameters | `(a, b) -> a + b` | Parentheses are required |
| With types | `(int a, int b) -> a + b` | Optional, Java usually infers them |
| Block body | `(a, b) -> { int s = a + b; return s * 2; }` | More than one statement |

⚠️ **Expression body vs block body:**
- `n -> n * 2` returns the value automatically. No `return`, no `;` inside, no braces
- `n -> { return n * 2; }` with braces needs an explicit `return` and `;`

```java
Runnable r = () -> System.out.println("Running!");
r.run();   // Running!

MathOp big = (a, b) -> { int s = a + b; return s * 2; };
big.apply(2, 3);   // 10
```

---

## 4. Built-in Functional Interfaces (`java.util.function`)

You rarely need to write your own interface. Java already provides the common shapes:

| Interface | Method | Takes | Returns | Example |
|---|---|---|---|---|
| `Predicate<T>` | `test(T)` | 1 value | `boolean` | `n -> n % 2 == 0` |
| `Function<T, R>` | `apply(T)` | 1 value | a value | `s -> s.length()` |
| `Consumer<T>` | `accept(T)` | 1 value | nothing | `s -> System.out.println(s)` |
| `Supplier<T>` | `get()` | nothing | a value | `() -> 42.0` |
| `BiFunction<T, U, R>` | `apply(T, U)` | 2 values | a value | `(a, b) -> a + b` |
| `UnaryOperator<T>` | `apply(T)` | 1 value | same type | `s -> s.toUpperCase()` |
| `BinaryOperator<T>` | `apply(T, T)` | 2 values | same type | `(a, b) -> a > b ? a : b` |
| `Runnable` (`java.lang`) | `run()` | nothing | nothing | `() -> System.out.println("Hi")` |

```java
import java.util.function.*;

Predicate<Integer> isEven = n -> n % 2 == 0;
Function<String, Integer> length = s -> s.length();
Consumer<String> printer = s -> System.out.println("> " + s);
Supplier<Double> number = () -> 42.0;

isEven.test(4);          // true
isEven.test(7);          // false
length.apply("Java");    // 4
printer.accept("hi");    // > hi
number.get();            // 42.0
```

💡 **How to pick one:** ask "what goes in, and what comes out?"
- Something in, `boolean` out → `Predicate`
- Something in, something out → `Function`
- Something in, nothing out → `Consumer`
- Nothing in, something out → `Supplier`

---

## 5. Combining Lambdas

Some built-in interfaces have **default methods** that join lambdas together.

**Predicate:** `and`, `or`, `negate`
```java
Predicate<Integer> isEven = n -> n % 2 == 0;
Predicate<Integer> positive = n -> n > 0;

isEven.and(positive).test(-4);   // false  (even, but not positive)
isEven.or(positive).test(-4);    // true   (even)
isEven.negate().test(4);         // false  (NOT even)
```

**Function:** `andThen`, `compose`
```java
Function<Integer, Integer> times2 = n -> n * 2;
Function<Integer, Integer> plus3  = n -> n + 3;

times2.andThen(plus3).apply(5);   // 13  (5 * 2 = 10, then + 3)
times2.compose(plus3).apply(5);   // 16  (5 + 3 = 8, then * 2)
```

⚠️ `andThen` runs **this first, then the other**. `compose` runs **the other first, then this**.

---

## 6. Method References (`::`)

When a lambda only calls one existing method, you can write a **method reference** instead.

| Kind | Method reference | Same as lambda |
|---|---|---|
| Static method | `Integer::parseInt` | `s -> Integer.parseInt(s)` |
| Instance method of the parameter | `String::length` | `s -> s.length()` |
| Instance method of a specific object | `System.out::println` | `x -> System.out.println(x)` |
| Constructor | `ArrayList::new` | `() -> new ArrayList<>()` |

```java
Function<String, Integer> parse = Integer::parseInt;
parse.apply("12") + 1;   // 13

Function<String, Integer> len = String::length;
len.apply("hello");      // 5

String prefix = "ID-";
Function<String, String> tag = prefix::concat;
tag.apply("7");          // ID-7

Supplier<ArrayList<String>> maker = ArrayList::new;
ArrayList<String> list = maker.get();   // a new empty list
```

💡 Use a method reference only when it's clearer. If the lambda does anything extra (`s -> s.length() + 1`), keep the lambda.

---

## 7. Lambdas with Collections

Collections from Lesson 9 accept lambdas directly:

| Method | Takes | What it does |
|---|---|---|
| `list.forEach(...)` | `Consumer` | Runs the lambda on every element |
| `list.removeIf(...)` | `Predicate` | Removes every element where it returns `true` |
| `list.replaceAll(...)` | `UnaryOperator` | Replaces every element with the result |
| `map.forEach(...)` | `BiConsumer` | Runs the lambda on every key and value |

```java
List<String> names = new ArrayList<>(List.of("maria", "alex", "leo", "priya"));

names.forEach(n -> System.out.print(n + " "));
// maria alex leo priya

names.removeIf(n -> n.length() <= 3);
// [maria, alex, priya]

names.replaceAll(n -> n.toUpperCase());
// [MARIA, ALEX, PRIYA]

names.forEach(System.out::println);
// MARIA
// ALEX
// PRIYA
```

```java
Map<String, Integer> grades = new LinkedHashMap<>();
grades.put("Alex", 90);
grades.put("Leo", 85);

grades.forEach((name, grade) -> System.out.println(name + "=" + grade));
// Alex=90
// Leo=85
```

⚠️ `List.of(...)` creates an **unmodifiable** list. `removeIf` and `replaceAll` on it throw `UnsupportedOperationException`, which is why the example wraps it in `new ArrayList<>(...)`.

---

## 8. Capturing Variables (Effectively Final)

A lambda can use local variables from the method around it, **but only if those variables never change**.

```java
int base = 10;
Function<Integer, Integer> addBase = n -> n + base;
addBase.apply(5);   // 15
```

```java
int base = 10;
base = 20;   // base is reassigned
Function<Integer, Integer> addBase = n -> n + base;
// ❌ error: local variables referenced from a lambda expression
//    must be final or effectively final
```

- **Effectively final** means you never reassign the variable after setting it, even without writing `final`
- This rule applies to **local variables**. Fields (`this.count`) can still be changed

---

## 📋 Quick Reference

| Concept | Key Point |
|---|---|
| Lambda | A nameless method passed as a value: `(params) -> body` |
| Functional interface | Exactly one abstract method. `@FunctionalInterface` enforces it |
| Expression body | `n -> n * 2`, returns automatically |
| Block body | `n -> { return n * 2; }`, needs `return` and `;` |
| `Predicate<T>` | Value in, `boolean` out (`test`) |
| `Function<T, R>` | Value in, value out (`apply`) |
| `Consumer<T>` | Value in, nothing out (`accept`) |
| `Supplier<T>` | Nothing in, value out (`get`) |
| Combining | `and` / `or` / `negate` (Predicate), `andThen` / `compose` (Function) |
| Method reference | `Class::method` when the lambda only calls one method |
| Collections | `forEach`, `removeIf`, `replaceAll`, `map.forEach` |
| Captured variables | Must be final or effectively final |