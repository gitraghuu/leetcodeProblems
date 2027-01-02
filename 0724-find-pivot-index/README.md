<h2><a href="https://leetcode.com/problems/find-pivot-index/">724. Find Pivot Index</a></h2><h3>Easy</h3><hr><p>Given an array of integers <code>nums</code>, calculate the <strong>pivot index</strong> of this array.</p>

<p>The <strong>pivot index</strong> is the index where the sum of all the numbers <strong>strictly</strong> to the left of the index is equal to the sum of all the numbers <strong>strictly</strong> to the index&#39;s right.</p>

<p>If the index is on the left edge of the array, then the left sum is <code>0</code> because there are no elements to the left. This also applies to the right edge of the array.</p>

<p>Return <em>the <strong>leftmost pivot index</strong></em>. If no such index exists, return <code>-1</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> nums = [1,7,3,6,5,6]
<strong>Output:</strong> 3
<strong>Explanation:</strong>
The pivot index is 3.
Left sum = nums[0] + nums[1] + nums[2] = 1 + 7 + 3 = 11
Right sum = nums[4] + nums[5] = 5 + 6 = 11
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> nums = [1,2,3]
<strong>Output:</strong> -1
<strong>Explanation:</strong>
There is no index that satisfies the conditions in the problem statement.</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> nums = [2,1,-1]
<strong>Output:</strong> 0
<strong>Explanation:</strong>
The pivot index is 0.
Left sum = 0 (no elements to the left of index 0)
Right sum = nums[1] + nums[2] = 1 + -1 = 0
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 10<sup>4</sup></code></li>
	<li><code>-1000 &lt;= nums[i] &lt;= 1000</code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Note:</strong> This question is the same as&nbsp;1991:&nbsp;<a href="https://leetcode.com/problems/find-the-middle-index-in-array/" target="_blank">https://leetcode.com/problems/find-the-middle-index-in-array/</a></p>

<!-- explanation:start -->
## Approach
The algorithm finds the leftmost pivot index by computing prefix sums on the fly rather than recalculating the sum of left and right elements repeatedly.

1. **Precomputing Total Sum**: 
   The algorithm first traverses the entire array once to compute `totalSum`, which is the sum of all elements in `nums`.

2. **Tracking Left and Right Sums**:
   - `leftSum` is initialized to `0` because there are no elements to the left of index `0`.
   - `eqiIdx` (or `equIdx`) is initialized to `-1` as a default indicating no pivot index has been found yet.
   - For any current index `i`, the sum of elements strictly to its right, `rightSum`, can be derived directly without iterating through the rest of the array:
     $$\text{rightSum} = \text{totalSum} - \text{leftSum} - \text{nums}[i]$$
     This works because the entire array's sum is composed of three disjoint parts: elements to the left of `i`, the element at `i` itself, and elements to the right of `i`.

3. **Finding the Leftmost Pivot**:
   - At each index `i`, check if `leftSum == rightSum`.
   - If they are equal, `i` is the pivot index. Because the loop iterates from left to right (from index `0` upwards), the first index that satisfies this condition is guaranteed to be the leftmost pivot index. The code records `i` in `eqiIdx` and breaks immediately.
   - If they are not equal, `nums[i]` is added to `leftSum` to include it for the next iteration, and the loop advances to index `i + 1`.

4. **Loop Invariant**:
   At the start of iteration `i`, `leftSum` holds the exact sum of all elements in `nums[0 ... i - 1]` (which is `0` when `i = 0`).

---

## Dry Run

Consider the input: `nums = [1, 7, 3, 6, 5, 6]`

1. First loop: Compute `totalSum = 1 + 7 + 3 + 6 + 5 + 6 = 28`.
2. Initialize: `leftSum = 0`, `eqiIdx = -1`.

| Iteration `i` | `nums[i]` | `leftSum` | `rightSum` (`totalSum - leftSum - nums[i]`) | Condition (`leftSum == rightSum`) | `eqiIdx` | Action / Next `leftSum` |
|:---:|:---:|:---:|:---:|:---:|:---:|:---|
| `0` | `1` | `0` | $28 - 0 - 1 = 27$ | `0 == 27` (False) | `-1` | `leftSum` becomes $0 + 1 = 1$ |
| `1` | `7` | `1` | $28 - 1 - 7 = 20$ | `1 == 20` (False) | `-1` | `leftSum` becomes $1 + 7 = 8$ |
| `2` | `3` | `8` | $28 - 8 - 3 = 17$ | `8 == 17` (False) | `-1` | `leftSum` becomes $8 + 3 = 11$ |
| `3` | `6` | `11` | $28 - 11 - 6 = 11$ | `11 == 11` (True) | `3` | Break loop |

After the loop terminates, `eqiIdx` is `3`, which is returned.

---

## Time Complexity
- **Total Sum Calculation**: The first `for` loop iterates through all $N$ elements once, performing $O(1)$ operations per element. This takes $O(N)$ time.
- **Pivot Search**: The second `for` loop runs at most $N$ times. In each iteration, it performs arithmetic operations ($O(1)$) and a comparison ($O(1)$). This takes $O(N)$ time in the worst case.
- **Total Time Complexity**: $O(N) + O(N) = O(N)$, where $N$ is the number of elements in `nums`.

---

## Space Complexity
- **Variables**: The code uses a fixed number of integer variables: `totalSum`, `leftSum`, `eqiIdx`, and `rightSum` (along with the loop counter `i`).
- **Auxiliary Data Structures**: No additional arrays, lists, or dynamically allocated structures are used.
- **Total Space Complexity**: $O(1)$ auxiliary space.

---

## Algorithm Flowchart

```mermaid
flowchart TD
    Start["Start pivotIndex(nums)"] --> CheckEmpty{"Is nums empty?"}
    CheckEmpty -- Yes --> RetNegOne["Return -1"]
    CheckEmpty -- No --> InitTotal["Initialize totalSum = 0"]
    InitTotal --> Loop1Cond{"More elements to sum?"}
    Loop1Cond -- Yes --> AddTotal["totalSum += element"]
    AddTotal --> Loop1Cond
    Loop1Cond -- No --> InitVars["Initialize leftSum = 0, eqiIdx = -1, i = 0"]
    InitVars --> Loop2Cond{"i < nums.size()?"}
    Loop2Cond -- Yes --> CalcRight["rightSum = totalSum - leftSum - nums[i]"]
    CalcRight --> CheckEqual{"leftSum == rightSum?"}
    CheckEqual -- Yes --> SetPivot["eqiIdx = i"]
    SetPivot --> BreakLoop["Break loop"]
    CheckEqual -- No --> UpdateLeft["leftSum += nums[i]"]
    UpdateLeft --> IncI["i++"]
    IncI --> Loop2Cond
    Loop2Cond -- No --> ReturnResult["Return eqiIdx"]
    BreakLoop --> ReturnResult
```
<!-- explanation:end -->
