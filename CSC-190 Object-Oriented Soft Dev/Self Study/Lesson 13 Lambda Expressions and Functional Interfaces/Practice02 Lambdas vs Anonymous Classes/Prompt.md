# Lesson 13: Practice 2: 'Lambdas vs Anonymous Classes'

---

## The Situation

In Practice 1 you wrote the bracket formatter as an anonymous class: five lines of code to say "wrap the text in brackets." This practice rewrites it as a lambda, then uses lambdas for new formatters.

**Start by copying** your `TextFormatter.java` from Practice 1 into this folder, along with your `applyFormat` method. You don't need `UpperCaseFormatter` this time.

---

## Step 1: Same formatter, two ways

In `main`, create two variables that do **exactly the same thing**:

```java
TextFormatter bracketAnon = new TextFormatter() {
    // the anonymous class from Practice 1: "hello" becomes "[hello]"
};

TextFormatter bracketLambda = /* write it as a one-line lambda */;
```

Above `bracketLambda`, write a comment listing **what the lambda left out** compared to the anonymous class (for example `new TextFormatter()`).

## Step 2: A block-body lambda

Create a formatter `reverse` **as a lambda** (not an anonymous class) that reverses the text: `hello` becomes `olleh`.

Use a **block body** (curly braces) with a `StringBuilder` inside, at least two statements, and an explicit `return`:

```java
TextFormatter reverse = t -> {
    // your statements here
    return /* the result */;
};
```

## Step 3: Pass a lambda directly

Call `applyFormat` **without making a variable first**. Write the lambda inside the method call itself, so it replaces every space with a dash: `hello world` becomes `hello-world`.

```java
applyFormat(text, /* lambda goes here */)
```

## Step 4: Capture a variable

Create a local variable:

```java
String prefix = ">> ";
```

Then create a formatter `addPrefix` as a lambda that puts `prefix` in front of the text.

## Step 5: Break the capture rule on purpose

Right after `String prefix = ">> ";`, temporarily add `prefix = "-- ";`.

- Compile it. The build will **fail** with an error like: `local variables referenced from a lambda expression must be final or effectively final`
- Delete the line so it compiles again
- Leave a comment next to `prefix` explaining the error in your own words

## Step 6: Default methods still work

Call `formatTwice` on `bracketLambda`. A lambda is still a `TextFormatter` object, so it gets the default method too.

---

## In Your `main`

Using the text `"hello world"`, print in this order:

- `applyFormat` with `bracketAnon`
- `applyFormat` with `bracketLambda`
- `applyFormat` with `reverse`
- `applyFormat` with the dash lambda from Step 3
- `applyFormat` with `addPrefix`
- `bracketLambda.formatTwice(text)`

**Expected output:**
```
[hello world]
[hello world]
dlrow olleh
hello-world
>> hello world
[[hello world]]
```

---

## Pass Criteria

- The code compiles and runs with the output above
- `bracketLambda`, `addPrefix`, and the Step 3 formatter are one-line lambdas
- `reverse` uses a block body with `return`
- There are comments for Step 1 (what the lambda left out) and Step 5 (the error)

---

## My Notes

*(Write anything you want to remember about this practice here)*