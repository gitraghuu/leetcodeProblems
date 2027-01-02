<h2><a href="https://leetcode.com/problems/max-consecutive-ones-iii/">1004. Max Consecutive Ones III</a></h2><h3>Medium</h3><hr><p>Given a binary array <code>nums</code> and an integer <code>k</code>, return <em>the maximum number of consecutive </em><code>1</code><em>&#39;s in the array if you can flip at most</em> <code>k</code> <code>0</code>&#39;s.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
<strong>Output:</strong> 6
<strong>Explanation:</strong> [1,1,1,0,0,<u><strong>1</strong>,1,1,1,1,<strong>1</strong></u>]
Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3
<strong>Output:</strong> 10
<strong>Explanation:</strong> [0,0,<u>1,1,<strong>1</strong>,<strong>1</strong>,1,1,1,<strong>1</strong>,1,1</u>,0,0,0,1,1,1,1]
Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 10<sup>5</sup></code></li>
	<li><code>nums[i]</code> is either 0 or 1.</li>
	<li><code>0 &lt;= k &lt;= nums.length</code></li>
</ul>

<!-- explanation:start -->
## Approach
The algorithm uses a non-shrinking sliding window defined by two pointers, `i` (the left boundary) and `j` (the right boundary). Instead of keeping a separate counter for zeros, the variable `k` is used directly as an allowance:
- Extending the window: For every element at `nums[j]`, if it is `0`, `k` is decremented by 1.
- Shifting the window: If `k < 0`, the current window contains more than the allowed number of zeros. To maintain the maximum window size achieved so far, the left pointer `i` advances by one (`i++`), discarding `nums[i]`. If the element that was left behind was a `0`, `k` is incremented back by 1 (`k++`). Because of short-circuit evaluation, `i` only increments when `k < 0`.

Why it works:
The window expands whenever valid (`k >= 0`) and shifts forward by one element whenever invalid (`k < 0`), never shrinking. 

Invariant:
At the end of each iteration `j`, the window length `j - i + 1` is equal to the maximum valid subarray length found up to index `j`. If `k >= 0`, the window is currently valid. If `k < 0`, exactly one excess `0` is in the window, keeping the window size constant until enough `1`s are encountered or a `0` is discarded to restore `k >= 0`. When the loop finishes at `j = nums.length`, the difference `j - i` gives the maximum valid window size observed.

## Dry Run
Input: `nums = [1, 0, 1, 0]`, `k = 1`

| Iteration `j` | `nums[j]` | Action on `k` (`nums[j] == 0`) | `k < 0`? | Sub-expression `nums[i++] == 0` | Action on `k` (`k++`) | `i` after step | `k` after step | Window size `j - i + 1` |
|---|---|---|---|---|---|---|---|---|
| Before loop | - | - | - | - | - | 0 | 1 | - |
| 0 | 1 | No change | False | Not evaluated | None | 0 | 1 | 1 |
| 1 | 0 | `k` becomes 0 | False | Not evaluated | None | 0 | 0 | 2 |
| 2 | 1 | No change | False | Not evaluated | None | 0 | 0 | 3 |
| 3 | 0 | `k` becomes -1 | True | `nums[0] == 0` is `1 == 0` (False), `i` becomes 1 | None | 1 | -1 | 3 |
| End (`j = 4`) | - | - | - | - | - | 1 | -1 | Result: `j - i = 4 - 1 = 3` |

## Time Complexity
- Iteration bound: The loop index `j` increments from `0` to `nums.length - 1`, running exactly $N$ times, where $N$ is the number of elements in `nums`.
- Inside the loop: Each check, increment, or decrement operation takes $O(1)$ constant time.
- Total Time Complexity: $O(N)$.

## Space Complexity
- Variable storage: Only two integer pointer variables (`i` and `j`) and the input parameter `k` are maintained.
- Additional memory: No dynamic data structures or auxiliary arrays are allocated.
- Total Space Complexity: $O(1)$.

## Algorithm Flowchart
```mermaid
flowchart TD
    A["Check if nums is empty"] -->|Yes| B["Return 0"]
    A -->|No| C["Initialize i = 0, j = 0"]
    C --> D{"j < nums.length?"}
    D -->|Yes| E{"nums[j] == 0?"}
    E -->|Yes| F["k--"]
    E -->|No| G{"k < 0?"}
    F --> G
    G -->|Yes| H{"nums[i++] == 0?"}
    G -->|No| K["j++"]
    H -->|Yes| I["k++"]
    H -->|No| K
    I --> K
    K --> D
    D -->|No| L["Return j - i"]
```
<!-- explanation:end -->
