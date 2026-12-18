# Bucket Sort
> A distribution sort: spread values into buckets by range, sort each bucket, then join them.

---

## 1. The Idea

Instead of comparing every element against every other element, bucket sort uses each value's **size** to decide roughly where it belongs. Values that are close together land in the same bucket. Each bucket is small, so sorting it is cheap. Reading the buckets out in order gives the sorted result.

(Think: sorting exam papers by score. You first drop them into piles for 0-19, 20-39, 40-59 and so on, tidy up each pile, then stack the piles in order.)

---

## 2. When to Use It

| ✅ Good fit | ❌ Poor fit |
|---|---|
| Values are spread **fairly evenly** across a known range | Values are clustered (most land in one bucket) |
| Numbers within a known min and max | A huge range with few values (wasted buckets) |
| Decimals between 0 and 1, scores, ages, prices | Data with no numeric key to bucket by |
| You need a **stable** sort (with a stable inner sort) | Memory is very tight (needs extra space) |

---

## 3. The Formulas

Use **n buckets**, where n is the number of elements. Each value is first **normalized** to a number between 0 and just under 1, then scaled to a bucket index from 0 to n-1.

**Non-negative values (form used in the video):**
```
normalized = num / (max + 1)
bucketNo   = int(n * normalized)
```

**General form (works with negative values too):**
```
normalized = (num - min) / (max - min + 1)
bucketNo   = int(n * normalized)
```

| Piece | Why it is there |
|---|---|
| `num - min` | Shifts the smallest value to 0, so negatives work |
| `max - min + 1` | The **+1** keeps normalized strictly below 1, so the largest value never produces index n (out of bounds) |
| `n * normalized` | Stretches the 0-to-1 value across the n buckets |
| `int(...)` | Truncates down to a whole bucket index (0 to n-1) |

⚠️ **Watch out:** in Java, make sure the division is done in decimals. Cast first, as in `(double) (num - min) / (max - min + 1)`. Integer division would make every normalized value 0.

---

## 4. Worked Example

Input: `[31, 2, 30, 1, 100, 0]`, so **n = 6** and **max = 100**. Every value is divided by `max + 1 = 101`.

### Step 1: Compute each bucket number

| num | normalized = num / 101 | n * normalized | bucketNo |
|---|---|---|---|
| 31 | 31 / 101 | 6 * 31/101 = 1.84 | 1 |
| 2 | 2 / 101 | 6 * 2/101 = 0.12 | 0 |
| 30 | 30 / 101 | 6 * 30/101 = 1.78 | 1 |
| 1 | 1 / 101 | 6 * 1/101 = 0.06 | 0 |
| 100 | 100 / 101 | 6 * 100/101 = 5.94 | 5 |
| 0 | 0 / 101 | 6 * 0 = 0.00 | 0 |

### Step 2: Buckets after distribution, then after sorting each one

| Bucket | After distribution (input order) | After sorting the bucket |
|---|---|---|
| 0 | `[2, 1, 0]` | `[0, 1, 2]` |
| 1 | `[31, 30]` | `[30, 31]` |
| 2 | `[ ]` | `[ ]` |
| 3 | `[ ]` | `[ ]` |
| 4 | `[ ]` | `[ ]` |
| 5 | `[100]` | `[100]` |

### Step 3: Concatenate the buckets in order
```
[0, 1, 2] + [30, 31] + [100]  =  [0, 1, 2, 30, 31, 100]
```

💡 **Tip:** buckets hold values in the order they arrived, so they still need sorting. Insertion sort is the usual choice because each bucket is small and insertion sort is fast on small lists.

---

## 5. The Algorithm

```
bucketSort(arr):
    n = length of arr
    if n <= 1: return
    find min and max of arr
    create n empty buckets

    for each num in arr:                       # distribute
        normalized = (num - min) / (max - min + 1)
        bucketNo   = int(n * normalized)
        add num to buckets[bucketNo]

    for each bucket in buckets:                # sort + gather
        insertion sort the bucket
        append its values to the output
```

---

## 6. Complexity

| Case | Time | When it happens |
|---|---|---|
| Best / average | O(n + k) | Values spread evenly, so each bucket holds about one item |
| Worst | O(n²) | Everything lands in one bucket and insertion sort does all the work |
| Space | O(n + k) | The buckets hold every element once (k = number of buckets) |

- **Stable?** Yes, as long as values are added to the end of their bucket in input order and the inner sort is stable (insertion sort is).
- **In place?** No. It needs extra memory for the buckets.

---

## 7. Java Implementation

```java
import java.util.ArrayList;
import java.util.List;

public class BucketSort {

    public static void bucketSort(int[] arr) {
        int n = arr.length;
        if (n <= 1) return;

        // 1. Find the range
        int min = arr[0], max = arr[0];
        for (int x : arr) {
            min = Math.min(min, x);
            max = Math.max(max, x);
        }

        // 2. Create n empty buckets
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            buckets.add(new ArrayList<>());
        }

        // 3. Distribute
        for (int x : arr) {
            double normalized = (double) (x - min) / (max - min + 1);
            int bucketNo = (int) (n * normalized);
            buckets.get(bucketNo).add(x);
        }

        // 4. Sort each bucket and gather
        int pos = 0;
        for (List<Integer> bucket : buckets) {
            insertionSort(bucket);
            for (int x : bucket) {
                arr[pos++] = x;
            }
        }
    }

    private static void insertionSort(List<Integer> b) {
        for (int i = 1; i < b.size(); i++) {
            int key = b.get(i);
            int j = i - 1;
            while (j >= 0 && b.get(j) > key) {
                b.set(j + 1, b.get(j));
                j--;
            }
            b.set(j + 1, key);
        }
    }
}
```

**Tested results:**

| Input | Output |
|---|---|
| `[31, 2, 30, 1, 100, 0]` | `[0, 1, 2, 30, 31, 100]` |
| `[5, -3, 8, -3, 0]` | `[-3, -3, 0, 5, 8]` |
| `[7, 7, 7]` | `[7, 7, 7]` |
| `[42]` | `[42]` |
| `[ ]` | `[ ]` |

---

## 8. Common Mistakes

- **Forgetting the +1** in `max - min + 1`: the largest value gets index n and causes an index-out-of-bounds error.
- **Integer division:** in Java, `x / (max + 1)` with ints is 0 for every x below the divisor. Cast to `double` first.
- **Skipping the inner sort:** values inside a bucket are in arrival order, not sorted order.
- **Using the non-negative formula on negative numbers:** it produces negative indexes. Subtract `min` first.
- **Using it on clustered data:** performance collapses toward O(n²). Use a general sort instead.

---

## 📋 Quick Reference

| Step | Action |
|---|---|
| 1 | n = number of elements; find min and max |
| 2 | Create n empty buckets |
| 3 | For each value: `bucketNo = int(n * (num - min) / (max - min + 1))` |
| 4 | Add the value to the end of `buckets[bucketNo]` |
| 5 | Insertion sort each bucket |
| 6 | Concatenate buckets 0 to n-1 |