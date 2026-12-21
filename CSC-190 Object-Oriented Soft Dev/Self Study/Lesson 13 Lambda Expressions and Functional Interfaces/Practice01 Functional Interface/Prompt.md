# Lesson 13: Practice 1: 'Functional Interfaces'

---

## The Situation

You need a way to format text, and you want to swap the formatting rule without changing the method that uses it. This practice uses **no lambdas yet**. You'll use a regular class and an anonymous class, which you already know. Practice 2 is where lambdas come in.

---

## Step 1: Create the functional interface

Create an interface `TextFormatter` with **one** abstract method:

```java
String format(String text);
```

Put `@FunctionalInterface` above the interface.

## Step 2: Prove what `@FunctionalInterface` does

Temporarily add a **second** abstract method to `TextFormatter`, for example `String trim(String text);`.

- Compile it. The build will **fail** with an error like: `Unexpected @FunctionalInterface annotation ... TextFormatter is not a functional interface`
- Delete the second method so it compiles again
- Above the interface, write a comment in your own words: what the error said, and why it happened

## Step 3: Add a default method

Add this **default** method to `TextFormatter`:

```java
default String formatTwice(String text) {
    return format(format(text));
}
```

It should still compile with `@FunctionalInterface`. A default method has a body, so it isn't abstract and doesn't count.

## Step 4: Implement it with a regular class

Create a class `UpperCaseFormatter` in its own file. It implements `TextFormatter`, and `format` returns the text in uppercase.

You only need to write `format`. `formatTwice` already has a body in the interface, so the class gets it for free.

## Step 5: Implement it with an anonymous class

In `main`, store **two formatter objects in variables**:

```java
TextFormatter upper = new UpperCaseFormatter();   // the class from Step 4
TextFormatter bracket = new TextFormatter() {      // an anonymous class
    // write format here: "hello" becomes "[hello]"
};
```

You'll reuse these same two variables for every line in `main`.

## Step 6: Write a method that accepts the interface

```java
public static String applyFormat(String text, TextFormatter formatter)
```

It returns the result of calling `format` on the given formatter. This method must not know which formatter it gets.

---

## In Your `main`

Using the text `"hello world"` and the two variables from Step 5:

- Print `applyFormat(text, upper)`
- Print `applyFormat(text, bracket)`
- Print `bracket.formatTwice(text)`
- Print `upper.formatTwice(text)`

**Expected output:**
```
HELLO WORLD
[hello world]
[[hello world]]
HELLO WORLD
```

The last line is the same as the first, because uppercasing text that's already uppercase changes nothing.

---

## Pass Criteria

- The code compiles and runs with the output above
- `TextFormatter` has `@FunctionalInterface`, exactly one abstract method, and the default method
- There's a comment describing the Step 2 error
- `applyFormat` takes a `TextFormatter`, not a specific formatter class

---

## My Notes

*(Write anything you want to remember about this practice here)*