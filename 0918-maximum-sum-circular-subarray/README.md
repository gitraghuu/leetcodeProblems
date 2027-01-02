<h2><a href="https://leetcode.com/problems/maximum-sum-circular-subarray/">918. Maximum Sum Circular Subarray</a></h2><h3>Medium</h3><hr><p>Given a <strong>circular integer array</strong> <code>nums</code> of length <code>n</code>, return <em>the maximum possible sum of a non-empty <strong>subarray</strong> of </em><code>nums</code>.</p>

<p>A <strong>circular array</strong> means the end of the array connects to the beginning of the array. Formally, the next element of <code>nums[i]</code> is <code>nums[(i + 1) % n]</code> and the previous element of <code>nums[i]</code> is <code>nums[(i - 1 + n) % n]</code>.</p>

<p>A <strong>subarray</strong> may only include each element of the fixed buffer <code>nums</code> at most once. Formally, for a subarray <code>nums[i], nums[i + 1], ..., nums[j]</code>, there does not exist <code>i &lt;= k1</code>, <code>k2 &lt;= j</code> with <code>k1 % n == k2 % n</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> nums = [1,-2,3,-2]
<strong>Output:</strong> 3
<strong>Explanation:</strong> Subarray [3] has maximum sum 3.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> nums = [5,-3,5]
<strong>Output:</strong> 10
<strong>Explanation:</strong> Subarray [5,5] has maximum sum 5 + 5 = 10.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> nums = [-3,-2,-3]
<strong>Output:</strong> -2
<strong>Explanation:</strong> Subarray [-2] has maximum sum -2.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>n == nums.length</code></li>
	<li><code>1 &lt;= n &lt;= 3 * 10<sup>4</sup></code></li>
	<li><code>-3 * 10<sup>4</sup> &lt;= nums[i] &lt;= 3 * 10<sup>4</sup></code></li>
</ul>

<!-- explanation:start -->
## Approach

The maximum sum of a circular subarray can occur in one of two configurations:
1. **Non-wrapping subarray:** The maximum subarray does not cross the boundary of the array. This is standard and can be found using Kadane's algorithm to determine the maximum contiguous subarray sum (`maxSum`).
2. **Wrapping subarray:** The maximum subarray wraps around the ends of the array. A wrapping subarray consists of a prefix and a suffix of the array. Maximizing this circular sum is equivalent to minimizing the contiguous subarray left out in the middle. Subtracting the minimum contiguous subarray sum (`minSum`) from the array's total sum (`total - minSum`) yields the maximum circular sum.

The algorithm tracks both the maximum contiguous subarray sum and the minimum contiguous subarray sum in a single pass using Kadane's algorithm for both:
- `currMax` stores the maximum subarray sum ending at the current position, and `maxSum` maintains the global maximum subarray sum.
- `currMin` stores the minimum subarray sum ending at the current position, and `minSum` maintains the global minimum subarray sum.
- `total` accumulates the sum of all elements in the array.

**Loop Invariant:**
At the end of iteration $i$, `currMax` is the maximum subarray sum ending at index $i$, `maxSum` is the maximum contiguous subarray sum within `nums[0...i]`, `currMin` is the minimum subarray sum ending at index $i$, `minSum` is the minimum contiguous subarray sum within `nums[0...i]`, and `total` is the sum of all elements in `nums[0...i]`.

**Final Selection:**
- If all elements in the array are negative, `maxSum` will be $\le 0$. In this case, `total` equals `minSum`, making `total - minSum = 0` (which would represent an empty subarray). Since the problem requires a non-empty subarray, the algorithm returns `maxSum` directly.
- Otherwise, the result is the larger of the non-wrapping maximum (`maxSum`) and the wrapping maximum (`total - minSum`).

## Dry Run

Consider the input: `nums = [5, -3, 5]`

### Initialization
- `total = 0`
- `maxSum = nums[0] = 5`
- `minSum = nums[0] = 5`
- `currMax = 0`
- `currMin = 0`

### Iterations

| Step | `i` | `nums[i]` | `currMax = max(currMax + nums[i], nums[i])` | `maxSum = max(maxSum, currMax)` | `currMin = min(currMin + nums[i], nums[i])` | `minSum = min(minSum, currMin)` | `total += nums[i]` |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| Before loop | - | - | `0` | `5` | `0` | `5` | `0` |
| Iteration 1 | `0` | `5` | `max(0 + 5, 5) = 5` | `max(5, 5) = 5` | `min(0 + 5, 5) = 5` | `min(5, 5) = 5` | `0 + 5 = 5` |
| Iteration 2 | `1` | `-3` | `max(5 - 3, -3) = 2` | `max(5, 2) = 5` | `min(5 - 3, -3) = -3` | `min(5, -3) = -3` | `5 + (-3) = 2` |
| Iteration 3 | `2` | `5` | `max(2 + 5, 5) = 7` | `max(5, 7) = 7` | `min(-3 + 5, 5) = 2` | `min(-3, 2) = -3` | `2 + 5 = 7` |

### Post-Loop
- Check condition: `maxSum > 0` $\rightarrow$ `7 > 0` (True).
- Return: `max(maxSum, total - minSum) = max(7, 7 - (-3)) = max(7, 10) = 10`.

## Time Complexity

- **Initialization:** Declaring and assigning initial variables takes $O(1)$ time.
- **Loop:** The loop iterates through the array of size $n$ exactly once. Each iteration performs a constant number of comparisons and arithmetic operations ($O(1)$). Thus, the loop takes $O(n)$ time.
- **Result Computation:** A final comparison and ternary operation takes $O(1)$ time.
- **Total Time Complexity:** $O(n)$, where $n$ is the length of `nums`.

## Space Complexity

- **Variables:** The algorithm allocates memory only for scalar integer variables: `total`, `maxSum`, `minSum`, `currMax`, `currMin`, and loop counter `i`.
- **Auxiliary Storage:** No additional arrays, lists, or recursive call stacks are created.
- **Total Space Complexity:** $O(1)$ auxiliary space.

## Algorithm Flowchart

```mermaid
flowchart TD
    Start["Start"] --> CheckEmpty{"Is nums empty?"}
    CheckEmpty -- "Yes" --> ReturnZero["Return 0"]
    CheckEmpty -- "No" --> Init["Initialize: total = 0, maxSum = nums[0], minSum = nums[0], currMax = 0, currMin = 0, i = 0"]
    Init --> LoopCond{"i < nums.length?"}
    LoopCond -- "Yes" --> UpdateCurrMax["currMax = max(currMax + nums[i], nums[i])"]
    UpdateCurrMax --> UpdateMaxSum["maxSum = max(maxSum, currMax)"]
    UpdateMaxSum --> UpdateCurrMin["currMin = min(currMin + nums[i], nums[i])"]
    UpdateCurrMin --> UpdateMinSum["minSum = min(minSum, currMin)"]
    UpdateMinSum --> UpdateTotal["total += nums[i]"]
    UpdateTotal --> Increment["i++"]
    Increment --> LoopCond
    LoopCond -- "No" --> CheckAllNeg{"maxSum > 0?"}
    CheckAllNeg -- "Yes" --> RetMax["Return max(maxSum, total - minSum)"]
    CheckAllNeg -- "No" --> RetNeg["Return maxSum"]
```
<!-- explanation:end -->
