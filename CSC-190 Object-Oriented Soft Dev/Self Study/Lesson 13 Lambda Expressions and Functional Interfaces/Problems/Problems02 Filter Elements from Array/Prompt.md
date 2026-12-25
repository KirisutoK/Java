# Lesson 13: Problems 2: 'Filter Elements from Array'

**Topic:** Lambdas, `BiPredicate`, Arrays

*(Based on LeetCode 2634, written for Java)*

---

Given an integer array `arr` and a filtering function `fn`, return a **new array** containing only the elements that pass the filter.

`fn` takes **two** arguments:
- `n`: the element, `arr[i]`
- `i`: its index

An element is kept if `fn.test(arr[i], i)` returns `true`. The kept elements stay in their original order.

Solve it **without** using `Arrays.stream()` or any other Stream method.

```java
public static int[] filter(int[] arr, BiPredicate<Integer, Integer> fn)
```

💡 `BiPredicate<T, U>` is the two-argument version of `Predicate`. It's in `java.util.function`, and its method is `test(T, U)`, which returns a `boolean`.

---

### Example 1

```
Input:  arr = [0, 10, 20, 30], fn = (n, i) -> n > 10
Output: [20, 30]
```
**Explanation:** Only `20` and `30` are greater than `10`.

### Example 2

```
Input:  arr = [1, 2, 3], fn = (n, i) -> i == 0
Output: [1]
```
**Explanation:** The function checks the **index**, not the value. Only index `0` passes.

### Example 3

```
Input:  arr = [-2, -1, 0, 1, 2], fn = (n, i) -> n + 1 != 0
Output: [-2, 0, 1, 2]
```
**Explanation:** Only `-1` gives `n + 1 == 0`, so it's the only element removed.

### Example 4

```
Input:  arr = [], fn = (n, i) -> true
Output: []
```

### Example 5

```
Input:  arr = [5, 8, 3, 6, 7], fn = (n, i) -> i % 2 == 0 && n > 4
Output: [5, 7]
```
**Explanation:** The even indices hold `5`, `3` and `7`. Of those, only `5` and `7` are greater than `4`.

---

### Constraints

- `0 <= arr.length <= 1000`
- `-10^9 <= arr[i] <= 10^9`

---

### Follow-up

An `int[]` has a fixed size, but you don't know the output size until you've filtered. Can you solve it **without** an `ArrayList` or any other collection, using only arrays?

---

## Testing

In `main`, call `filter` on all five examples and print each result with `Arrays.toString()`.

---

## My Notes

*(Write anything you want to remember about this problem here)*