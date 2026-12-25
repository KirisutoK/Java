# Lesson 13: Problems 1: 'Function Composition'

**Topic:** Lambdas, `Function`

*(Based on LeetCode 2629, written for Java)*

---

Given a list of functions `[f1, f2, f3, ..., fn]`, return a **new function** `fn` that is the **composition** of all of them.

The composition of `[f(x), g(x), h(x)]` is `f(g(h(x)))`. The functions are applied **from right to left**: the last function in the list runs first.

The composition of an **empty** list is the **identity function**: it returns its input unchanged, `f(x) = x`.

```java
public static Function<Integer, Integer> compose(List<Function<Integer, Integer>> functions)
```

You return a `Function`, not a number. The caller then runs it with `.apply(x)`.

---

### Example 1

```
Input:  functions = [x -> x + 1, x -> x * x, x -> 2 * x], x = 4
Output: 65
```
**Explanation:** Right to left, starting with `x = 4`:
- `2 * 4 = 8`
- `8 * 8 = 64`
- `64 + 1 = 65`

### Example 2

```
Input:  functions = [x -> 10 * x, x -> 10 * x, x -> 10 * x], x = 1
Output: 1000
```
**Explanation:** `10 * 1 = 10`, then `10 * 10 = 100`, then `10 * 100 = 1000`.

### Example 3

```
Input:  functions = [], x = 42
Output: 42
```
**Explanation:** An empty list gives the identity function, so `42` comes back unchanged.

### Example 4

```
Input:  functions = [x -> x - 3, x -> x * 2], x = 5
Output: 7
```
**Explanation:** `5 * 2 = 10` first, then `10 - 3 = 7`. Running them left to right would give `(5 - 3) * 2 = 4`, which is wrong.

---

### Constraints

- `-1000 <= x <= 1000`
- `0 <= functions.size() <= 1000`
- Every function takes an `Integer` and returns an `Integer`

---

### Follow-up

Can you build the result using only `Function`'s own methods (`compose`, `andThen`, `Function.identity()`) and never call `.apply` inside `compose` itself?

---

## Testing

In `main`, call `compose(...)` on all four examples, then `.apply(x)`, and print each result.

💡 You can pass lambdas straight into `List.of(...)`:
```java
compose(List.of(x -> x + 1, x -> x * x, x -> 2 * x)).apply(4)
```

---

## My Notes

*(Write anything you want to remember about this problem here)*