<h2><a href="https://leetcode.com/problems/squares-of-a-sorted-array/">977. Squares of a Sorted Array</a></h2><h3>Easy</h3><hr><p>Given an integer array <code>nums</code> sorted in <strong>non-decreasing</strong> order, return <em>an array of <strong>the squares of each number</strong> sorted in non-decreasing order</em>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> nums = [-4,-1,0,3,10]
<strong>Output:</strong> [0,1,9,16,100]
<strong>Explanation:</strong> After squaring, the array becomes [16,1,0,9,100].
After sorting, it becomes [0,1,9,16,100].
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> nums = [-7,-3,2,3,11]
<strong>Output:</strong> [4,9,9,49,121]
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code><span>1 &lt;= nums.length &lt;= </span>10<sup>4</sup></code></li>
	<li><code>-10<sup>4</sup> &lt;= nums[i] &lt;= 10<sup>4</sup></code></li>
	<li><code>nums</code> is sorted in <strong>non-decreasing</strong> order.</li>
</ul>

<p>&nbsp;</p>
<strong>Follow up:</strong> Squaring each element and sorting the new array is very trivial, could you find an <code>O(n)</code> solution using a different approach?

<!-- explanation:start -->
## Approach
The algorithm uses a two-pointer approach to construct the sorted squared array in a single pass from right to left. 

Because the input array `nums` is sorted in non-decreasing order, the numbers with the largest squares will originate from either:
1. The most negative numbers at the beginning (left end, tracked by pointer `i`).
2. The largest positive numbers at the end (right end, tracked by pointer `j`).

At any given step, the absolute maximum value among all remaining unprocessed numbers is guaranteed to be either at index `i` or index `j`. By comparing the absolute values of `nums[i]` and `nums[j]`:
- If `|nums[i]| > |nums[j]|`, `nums[i]` produces the largest remaining square. It is placed at the current rightmost unfilled position `k` in the result array `res`, and `i` is incremented.
- Otherwise, `nums[j]` produces the largest (or equal) remaining square. It is placed at position `k`, and `j` is decremented.

**Loop Invariant:**
At the start of each iteration with index `k`:
- The sub-array `res[k + 1 ... n - 1]` contains the `(n - 1 - k)` largest squared values from `nums` in fully sorted non-decreasing order.
- The remaining unprocessed elements of `nums` are located within the inclusive range `nums[i ... j]`.

## Dry Run

Given input `nums = [-4, -1, 0, 3, 10]`, length `n = 5`, initialized `res = [0, 0, 0, 0, 0]`, `i = 0`, `j = 4`.

| Iteration `k` | `i` | `j` | `nums[i]` | `nums[j]` | `abs(nums[i]) > abs(nums[j])` | Action Taken | Updated Pointer | `res` |
|---|---|---|---|---|---|---|---|---|
| `k = 4` | `0` | `4` | `-4` | `10` | `4 > 10` (False) | `res[4] = 10 * 10 = 100` | `j = 3` | `[0, 0, 0, 0, 100]` |
| `k = 3` | `0` | `3` | `-4` | `3` | `4 > 3` (True) | `res[3] = (-4) * (-4) = 16` | `i = 1` | `[0, 0, 0, 16, 100]` |
| `k = 2` | `1` | `3` | `-1` | `3` | `1 > 3` (False) | `res[2] = 3 * 3 = 9` | `j = 2` | `[0, 0, 9, 16, 100]` |
| `k = 1` | `1` | `2` | `-1` | `0` | `1 > 0` (True) | `res[1] = (-1) * (-1) = 1` | `i = 2` | `[0, 1, 9, 16, 100]` |
| `k = 0` | `2` | `2` | `0` | `0` | `0 > 0` (False) | `res[0] = 0 * 0 = 0` | `j = 1` | `[0, 1, 9, 16, 100]` |

Loop terminates as `k` decrements past `0`. The returned result is `[0, 1, 9, 16, 100]`.

## Time Complexity
- **Two-pointer traversal:** The loop runs from `k = n - 1` down to `0`, performing exactly $n$ iterations. In each iteration, constant time operations $O(1)$ are executed: calculating absolute values, doing one comparison, performing one multiplication, and incrementing or decrementing a pointer.
- **Total Time Complexity:** $O(n)$, where $n$ is the number of elements in `nums`.

## Space Complexity
- **Auxiliary Space:** The algorithm uses a few scalar integer variables (`n`, `i`, `j`, `k`), which take $O(1)$ extra space.
- **Output Space:** The array `res` of size $n$ is allocated to store and return the squared values, requiring $O(n)$ space.

## Algorithm Flowchart

```mermaid
flowchart TD
    A["Start: Receive nums"] --> B["n = nums.size()"]
    B --> C{"Is n == 0?"}
    C -- "Yes" --> D["Return empty res"]
    C -- "No" --> E["Initialize res of size n, i = 0, j = n - 1, k = n - 1"]
    E --> F{"Is k >= 0?"}
    F -- "Yes" --> G{"abs(nums[i]) > abs(nums[j])?"}
    G -- "Yes" --> H["res[k] = nums[i] * nums[i]"]
    H --> I["i = i + 1"]
    G -- "No" --> J["res[k] = nums[j] * nums[j]"]
    J --> K["j = j - 1"]
    I --> L["k = k - 1"]
    K --> L
    L --> F
    F -- "No" --> M["Return res"]
```
<!-- explanation:end -->
