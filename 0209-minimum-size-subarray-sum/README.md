<h2><a href="https://leetcode.com/problems/minimum-size-subarray-sum/">209. Minimum Size Subarray Sum</a></h2><h3>Medium</h3><hr><p>Given an array of positive integers <code>nums</code> and a positive integer <code>target</code>, return <em>the <strong>minimal length</strong> of a </em><span data-keyword="subarray-nonempty"><em>subarray</em></span><em> whose sum is greater than or equal to</em> <code>target</code>. If there is no such subarray, return <code>0</code> instead.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> target = 7, nums = [2,3,1,2,4,3]
<strong>Output:</strong> 2
<strong>Explanation:</strong> The subarray [4,3] has the minimal length under the problem constraint.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> target = 4, nums = [1,4,4]
<strong>Output:</strong> 1
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> target = 11, nums = [1,1,1,1,1,1,1,1]
<strong>Output:</strong> 0
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= target &lt;= 10<sup>9</sup></code></li>
	<li><code>1 &lt;= nums.length &lt;= 10<sup>5</sup></code></li>
	<li><code>1 &lt;= nums[i] &lt;= 10<sup>4</sup></code></li>
</ul>

<p>&nbsp;</p>
<strong>Follow up:</strong> If you have figured out the <code>O(n)</code> solution, try coding another solution of which the time complexity is <code>O(n log(n))</code>.

<!-- explanation:start -->
## Approach
The algorithm uses a dynamic sliding window approach maintained by two pointers, `left` and `right`. 

The window begins empty. The `right` pointer expands the window by moving from index `0` to the end of the array, adding each element `nums[right]` to `currSum`. As soon as `currSum` meets or exceeds `target`, a valid window is found. At this point, the inner `while` loop checks if this window is the shortest seen so far and then shrinks the window from the left by subtracting `nums[left]` from `currSum` and advancing `left`. This shrinking continues until `currSum` falls below `target`, after which the `right` pointer resumes expanding the window.

This works because all elements in `nums` are positive:
1. Moving `right` forward strictly increases `currSum`.
2. Moving `left` forward strictly decreases `currSum`.
Once a window `nums[left...right]` reaches `target`, any larger window starting at `left` and ending after `right` would be strictly longer, so further expanding from the same `left` cannot yield a smaller minimal length. Therefore, `left` can safely move forward to search for shorter valid windows.

**Invariant:**
At the start of each iteration of the outer loop, `currSum` equals the sum of the elements in `nums[left...right - 1]`. Inside the `while` loop, whenever `currSum >= target`, `count` stores the minimum length of any valid subarray observed so far across all examined windows.

## Dry Run

Input: `target = 7`, `nums = [2, 3, 1, 2, 4, 3]`

| Step | `right` | `left` | `currSum` | `currSum >= target` | `right - left + 1` | `count` | Action |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| Initial | - | 0 | 0 | - | - | `INT_MAX` | Initialize variables |
| 1 | 0 | 0 | 2 | False (2 < 7) | - | `INT_MAX` | Add `nums[0]` (2) to `currSum` |
| 2 | 1 | 0 | 5 | False (5 < 7) | - | `INT_MAX` | Add `nums[1]` (3) to `currSum` |
| 3 | 2 | 0 | 6 | False (6 < 7) | - | `INT_MAX` | Add `nums[2]` (1) to `currSum` |
| 4 | 3 | 0 | 8 | True (8 >= 7) | 3 - 0 + 1 = 4 | 4 | Add `nums[3]` (2); `count = min(INT_MAX, 4)` |
| 5 | 3 | 1 | 6 | False (6 < 7) | - | 4 | Subtract `nums[0]` (2); `left` becomes 1 |
| 6 | 4 | 1 | 10 | True (10 >= 7) | 4 - 1 + 1 = 4 | 4 | Add `nums[4]` (4); `count = min(4, 4)` |
| 7 | 4 | 2 | 7 | True (7 >= 7) | 4 - 2 + 1 = 3 | 3 | Subtract `nums[1]` (3); `left` becomes 2; `count = min(4, 3)` |
| 8 | 4 | 3 | 6 | False (6 < 7) | - | 3 | Subtract `nums[2]` (1); `left` becomes 3 |
| 9 | 5 | 3 | 9 | True (9 >= 7) | 5 - 3 + 1 = 3 | 3 | Add `nums[5]` (3); `count = min(3, 3)` |
| 10 | 5 | 4 | 7 | True (7 >= 7) | 5 - 4 + 1 = 2 | 2 | Subtract `nums[3]` (2); `left` becomes 4; `count = min(3, 2)` |
| 11 | 5 | 5 | 3 | False (3 < 7) | - | 2 | Subtract `nums[4]` (4); `left` becomes 5 |
| End | 6 | 5 | 3 | - | - | 2 | `right == nums.size()`, loop terminates |

Final result returned: `count == INT_MAX ? 0 : count` returns `2`.

## Time Complexity

- **Outer Loop:** The `right` pointer starts at index `0` and increments by 1 in each step until it reaches the end of `nums`, running exactly $n$ times, where $n$ is the length of `nums`.
- **Inner Loop:** The `left` pointer starts at index `0` and only increments. Across the entire execution of the algorithm, `left` increments at most $n$ times because it never exceeds `right`.
- **Overall Time Complexity:** Each element is visited and added to `currSum` once by the `right` pointer and removed from `currSum` at most once by the `left` pointer. Therefore, the total number of operations is bounded by $2n$, giving a time complexity of $O(n)$.

## Space Complexity

- **Auxiliary Space:** The algorithm only allocates scalar variables: `count`, `left`, `currSum`, and `right`.
- **Overall Space Complexity:** No dynamically-sized data structures, recursion, or additional arrays are used. Therefore, the algorithm uses $O(1)$ auxiliary space.

## Algorithm Flowchart

```mermaid
flowchart TD
    A["Start"] --> B["Initialize count = INT_MAX, left = 0, currSum = 0, right = 0"]
    B --> C{"right < nums.length?"}
    C -- "No" --> D{"count == INT_MAX?"}
    D -- "Yes" --> E["Return 0"]
    D -- "No" --> F["Return count"]
    C -- "Yes" --> G["currSum += nums[right]"]
    G --> H{"currSum >= target?"}
    H -- "Yes" --> I["count = min(count, right - left + 1)"]
    I --> J["currSum -= nums[left]"]
    J --> K["left++"]
    K --> H
    H -- "No" --> L["right++"]
    L --> C
```
<!-- explanation:end -->
