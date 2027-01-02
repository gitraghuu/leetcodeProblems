<h2><a href="https://leetcode.com/problems/frequency-of-the-most-frequent-element/">1838. Frequency of the Most Frequent Element</a></h2><h3>Medium</h3><hr><p>The <strong>frequency</strong> of an element is the number of times it occurs in an array.</p>

<p>You are given an integer array <code>nums</code> and an integer <code>k</code>. In one operation, you can choose an index of <code>nums</code> and increment the element at that index by <code>1</code>.</p>

<p>Return <em>the <strong>maximum possible frequency</strong> of an element after performing <strong>at most</strong> </em><code>k</code><em> operations</em>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> nums = [1,2,4], k = 5
<strong>Output:</strong> 3<strong>
Explanation:</strong> Increment the first element three times and the second element two times to make nums = [4,4,4].
4 has a frequency of 3.</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> nums = [1,4,8,13], k = 5
<strong>Output:</strong> 2
<strong>Explanation:</strong> There are multiple optimal solutions:
- Increment the first element three times to make nums = [4,4,8,13]. 4 has a frequency of 2.
- Increment the second element four times to make nums = [1,8,8,13]. 8 has a frequency of 2.
- Increment the third element five times to make nums = [1,4,13,13]. 13 has a frequency of 2.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> nums = [3,9,6], k = 2
<strong>Output:</strong> 1
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 10<sup>5</sup></code></li>
	<li><code>1 &lt;= nums[i] &lt;= 10<sup>5</sup></code></li>
	<li><code>1 &lt;= k &lt;= 10<sup>5</sup></code></li>
</ul>

<!-- explanation:start -->
## Approach

The algorithm sorts the array and applies a sliding window to find the longest contiguous subarray whose elements can all be incremented to match the subarray's maximum element using at most `k` operations.

Sorting the array in non-decreasing order guarantees that for any contiguous window `nums[left...right]`, the largest element is always `nums[right]`. Because operations can only increment values, the optimal strategy for any window is to raise all elements in that window up to `nums[right]`.

The total sum needed to make every element in `nums[left...right]` equal to `nums[right]` is:
$$\text{Target Sum} = \text{nums}[right] \times (right - left + 1)$$

If the current sum of elements in the window is `total`, the number of operations required is:
$$\text{Operations} = (\text{nums}[right] \times (right - left + 1)) - \text{total}$$

The window is valid as long as:
$$\text{nums}[right] \times (right - left + 1) \le \text{total} + k$$

Whenever this inequality is violated, the target cannot be achieved with `k` operations. To fix this, the window shrinks from the left by subtracting `nums[left]` from `total` and incrementing `left` until the condition holds again.

**Loop Invariant:**
At the end of each iteration of the outer loop (after the inner `while` loop finishes), the subarray `nums[left...right]` represents a valid window where all elements can be made equal to `nums[right]` using at most `k` increments. The variable `res` maintains the maximum window length seen so far.

## Dry Run

Input: `nums = [3, 9, 6]`, `k = 2`
After sorting: `nums = [3, 6, 9]`

| Step | `right` | `nums[right]` | `total` (added) | Inner Loop Condition (`nums[right] * len > total + k`) | Action inside Inner Loop | `left` | Window `[left...right]` | `res` |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| Init | 0 | - | 0 | - | - | 0 | - | 0 |
| 1 | 0 | 3 | 3 | `3 * 1 > 3 + 2` $\rightarrow$ `3 > 5` (False) | None | 0 | `[3]` | $\max(0, 1) = 1$ |
| 2 | 1 | 6 | $3 + 6 = 9$ | `6 * 2 > 9 + 2` $\rightarrow$ `12 > 11` (True) | `total -= nums[0]` ($9 - 3 = 6$), `left = 1` | 1 | - | - |
| 2 cont. | 1 | 6 | 6 | `6 * 1 > 6 + 2` $\rightarrow$ `6 > 8` (False) | Exits inner loop | 1 | `[6]` | $\max(1, 1) = 1$ |
| 3 | 2 | 9 | $6 + 9 = 15$ | `9 * 2 > 15 + 2` $\rightarrow$ `18 > 17` (True) | `total -= nums[1]` ($15 - 6 = 9$), `left = 2` | 2 | - | - |
| 3 cont. | 2 | 9 | 9 | `9 * 1 > 9 + 2` $\rightarrow$ `9 > 11` (False) | Exits inner loop | 2 | `[9]` | $\max(1, 1) = 1$ |
| End | 3 | - | - | Outer loop condition `right < nums.length` is False | - | 2 | - | 1 |

Final returned result: `1`

## Time Complexity

- **Sorting:** $O(n \log n)$, where $n$ is the number of elements in `nums`.
- **Sliding Window:** $O(n)$. The pointer `right` moves from `0` to $n - 1$ exactly once. The pointer `left` only moves forward and advances at most $n$ times across the entire runtime. Thus, the inner `while` loop runs at most $n$ times in total.
- **Total Time Complexity:** $O(n \log n)$, dominated by the initial sort operation.

## Space Complexity

- **Auxiliary Space:** $O(1)$ extra space beyond sorting, as only scalar tracking variables (`left`, `right`, `res`, `total`) are used.
- **Sorting Space:** $O(\log n)$ to $O(n)$ depending on the internal implementation of the sorting algorithm (e.g., recursive call stack for introsort in C++ or dual-pivot quicksort in Java).

## Algorithm Flowchart

```mermaid
flowchart TD
    A["Start: Receive nums and k"] --> B{"nums is empty?"}
    B -- "Yes" --> C["Return 0"]
    B -- "No" --> D["Sort nums in ascending order"]
    D --> E["Initialize left = 0, right = 0, res = 0, total = 0"]
    E --> F{"right < nums.length?"}
    F -- "No" --> G["Return res as int"]
    F -- "Yes" --> H["total += nums[right]"]
    H --> I{"nums[right] * (right - left + 1) > total + k?"}
    I -- "Yes" --> J["total -= nums[left]"]
    J --> K["left++"]
    K --> I
    I -- "No" --> L["res = max(res, right - left + 1)"]
    L --> M["right++"]
    M --> F
```
<!-- explanation:end -->
