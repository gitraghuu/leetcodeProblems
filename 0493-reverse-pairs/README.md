<h2><a href="https://leetcode.com/problems/reverse-pairs/">493. Reverse Pairs</a></h2><h3>Hard</h3><hr><p>Given an integer array <code>nums</code>, return <em>the number of <strong>reverse pairs</strong> in the array</em>.</p>

<p>A <strong>reverse pair</strong> is a pair <code>(i, j)</code> where:</p>

<ul>
	<li><code>0 &lt;= i &lt; j &lt; nums.length</code> and</li>
	<li><code>nums[i] &gt; 2 * nums[j]</code>.</li>
</ul>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> nums = [1,3,2,3,1]
<strong>Output:</strong> 2
<strong>Explanation:</strong> The reverse pairs are:
(1, 4) --&gt; nums[1] = 3, nums[4] = 1, 3 &gt; 2 * 1
(3, 4) --&gt; nums[3] = 3, nums[4] = 1, 3 &gt; 2 * 1
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> nums = [2,4,3,5,1]
<strong>Output:</strong> 3
<strong>Explanation:</strong> The reverse pairs are:
(1, 4) --&gt; nums[1] = 4, nums[4] = 1, 4 &gt; 2 * 1
(2, 4) --&gt; nums[2] = 3, nums[4] = 1, 3 &gt; 2 * 1
(3, 4) --&gt; nums[3] = 5, nums[4] = 1, 5 &gt; 2 * 1
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 5 * 10<sup>4</sup></code></li>
	<li><code>-2<sup>31</sup> &lt;= nums[i] &lt;= 2<sup>31</sup> - 1</code></li>
</ul>

<!-- explanation:start -->
## Approach
The algorithm uses divide-and-conquer based on Merge Sort to count reverse pairs where $i < j$ and $\text{nums}[i] > 2 \times \text{nums}[j]$.

1. **Divide**: The array range `[left, right]` is recursively split in half at `mid = left + (right - left) / 2` until single-element ranges (`left >= right`) are reached, which contain zero reverse pairs.
2. **Count Across Halves**: Before merging two sorted halves (`nums[left...mid]` and `nums[mid+1...right]`), the function `countPairs` counts pairs $(i, j)$ such that $i$ is in the left half, $j$ is in the right half, and $\text{nums}[i] > 2 \times \text{nums}[j]$.
   - Because both halves are already sorted in non-decreasing order, as $i$ increases from `left` to `mid`, $\text{nums}[i]$ is non-decreasing.
   - A pointer `temp` starts at `mid + 1`. For the current `nums[i]`, `temp` advances as long as $\text{nums}[i] > 2 \times \text{nums}[\text{temp}]$.
   - When the condition fails or `temp` exceeds `right`, all elements from index `mid + 1` up to `temp - 1` satisfy the condition for that `nums[i]`. Thus, `temp - (mid + 1)` valid pairs are added to `count`.
   - Because $\text{nums}[i]$ never decreases, any element in the right half that satisfied the condition for $\text{nums}[i - 1]$ will also satisfy it for $\text{nums}[i]$. Therefore, `temp` does not need to reset to `mid + 1` for the next $i$; it continues advancing from its current position.
3. **Merge**: The two sorted halves are merged into a temporary buffer in non-decreasing order and copied back to `nums[left...right]`.

**Invariant**: Prior to executing `countPairs` and `merge`, both `nums[left...mid]` and `nums[mid+1...right]` are sorted in non-decreasing order. After `merge`, `nums[left...right]` is completely sorted. The total count returned is the sum of reverse pairs strictly within the left half, reverse pairs strictly within the right half, and reverse pairs spanning across the two halves.

---

## Dry Run

Input: `nums = [4, 3, 1]`

| Step / Function Call | `left` | `mid` | `right` | `nums` State | `i` | `temp` | Condition `nums[i] > 2 * nums[temp]` | Action / Calculation | Total `count` returned |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `mergeSort(0, 2)` | 0 | 1 | 2 | `[4, 3, 1]` | - | - | - | Split into `[0, 1]` and `[2, 2]` | Pending |
| `mergeSort(0, 1)` | 0 | 0 | 1 | `[4, 3, 1]` | - | - | - | Split into `[0, 0]` and `[1, 1]` | Pending |
| `mergeSort(0, 0)` | 0 | - | 0 | `[4, 3, 1]` | - | - | - | Base case `left >= right` | 0 |
| `mergeSort(1, 1)` | 1 | - | 1 | `[4, 3, 1]` | - | - | - | Base case `left >= right` | 0 |
| `countPairs(0, 0, 1)` | 0 | 0 | 1 | `[4, 3, 1]` | 0 | 1 | `4 > 2 * 3` (False) | Loop breaks; add `1 - (0 + 1) = 0` | 0 |
| `merge(0, 0, 1)` | 0 | 0 | 1 | `[3, 4, 1]` | - | - | - | Merge `[4]` and `[3]` -> `temp = [3, 4]` | - |
| `mergeSort(0, 1)` completes | 0 | 0 | 1 | `[3, 4, 1]` | - | - | - | Returns $0 + 0 + 0 = 0$ | 0 |
| `mergeSort(2, 2)` | 2 | - | 2 | `[3, 4, 1]` | - | - | - | Base case `left >= right` | 0 |
| `countPairs(0, 1, 2)` | 0 | 1 | 2 | `[3, 4, 1]` | 0 | 2 | `3 > 2 * 1` (True) | `temp` increments to 3 | - |
| `countPairs(0, 1, 2)` | 0 | 1 | 2 | `[3, 4, 1]` | 0 | 3 | `temp <= right` (False) | Loop breaks; add `3 - (1 + 1) = 1` | `count = 1` |
| `countPairs(0, 1, 2)` | 0 | 1 | 2 | `[3, 4, 1]` | 1 | 3 | `temp <= right` (False) | Loop doesn't run; add `3 - (1 + 1) = 1` | `count = 2` |
| `merge(0, 1, 2)` | 0 | 1 | 2 | `[1, 3, 4]` | - | - | - | Merge `[3, 4]` and `[1]` -> `temp = [1, 3, 4]` | - |
| `mergeSort(0, 2)` completes | 0 | 1 | 2 | `[1, 3, 4]` | - | - | - | Returns $0 + 0 + 2 = 2$ | 2 |

---

## Time Complexity
- **`countPairs`**: Pointer `i` moves from `left` to `mid` ($O(\text{mid} - \text{left} + 1)$), and pointer `temp` moves monotonically from `mid + 1` to at most `right + 1` ($O(\text{right} - \text{mid})$). Because `temp` is never decremented, both pointers together perform at most $O(\text{right} - \text{left} + 1)$ operations, which is $O(n)$ for a range of size $n$.
- **`merge`**: Standard two-pointer merge copies and compares elements in $O(\text{right} - \text{left} + 1)$ operations, which is $O(n)$.
- **`mergeSort` recursion**: The array is partitioned into two equal halves at each depth level, leading to a recursion tree of height $O(\log n)$. At each level of the tree, the sum of work done by `countPairs` and `merge` across all subarrays is $O(n)$.
- **Total Time Complexity**: $O(n \log n)$.

---

## Space Complexity
- **`temp` Array / Vector**: During each `merge` step, a temporary buffer of size $\text{right} - \text{left} + 1$ is allocated. At the topmost call, this requires $O(n)$ space.
- **Recursion Call Stack**: The maximum depth of the call stack generated by recursive calls to `mergeSort` is $O(\log n)$.
- **Total Auxiliary Space Complexity**: $O(n)$ due to the merge buffer.

---

## Algorithm Flowchart

```mermaid
flowchart TD
    A["Start reversePairs"] --> B{"nums.length == 0?"}
    B -- "Yes" --> C["Return 0"]
    B -- "No" --> D["Call mergeSort(nums, 0, nums.length - 1)"]
    D --> E{"left >= right?"}
    E -- "Yes" --> F["Return 0"]
    E -- "No" --> G["mid = left + (right - left) / 2"]
    G --> H["count = mergeSort(nums, left, mid) + mergeSort(nums, mid + 1, right)"]
    H --> I["countPairs: temp = mid + 1, i = left"]
    I --> J{"i <= mid?"}
    J -- "Yes" --> K{"temp <= right and nums[i] > 2 * nums[temp]?"}
    K -- "Yes" --> L["temp++"]
    L --> K
    K -- "No" --> M["count += temp - (mid + 1)"]
    M --> N["i++"]
    N --> J
    J -- "No" --> O["merge: merge sorted halves into temp array"]
    O --> P["Copy temp array elements back to nums[left...right]"]
    P --> Q["Return count"]
```
<!-- explanation:end -->
