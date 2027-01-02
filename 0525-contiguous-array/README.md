<h2><a href="https://leetcode.com/problems/contiguous-array/">525. Contiguous Array</a></h2><h3>Medium</h3><hr><p>Given a binary array <code>nums</code>, return <em>the maximum length of a contiguous subarray with an equal number of </em><code>0</code><em> and </em><code>1</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> nums = [0,1]
<strong>Output:</strong> 2
<strong>Explanation:</strong> [0, 1] is the longest contiguous subarray with an equal number of 0 and 1.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> nums = [0,1,0]
<strong>Output:</strong> 2
<strong>Explanation:</strong> [0, 1] (or [1, 0]) is a longest contiguous subarray with equal number of 0 and 1.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> nums = [0,1,1,1,1,1,0,0,0]
<strong>Output:</strong> 6
<strong>Explanation:</strong> [1,1,1,0,0,0] is the longest contiguous subarray with equal number of 0 and 1.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 10<sup>5</sup></code></li>
	<li><code>nums[i]</code> is either <code>0</code> or <code>1</code>.</li>
</ul>

<!-- explanation:start -->
## Approach
The algorithm transforms the problem of finding a balanced subarray of `0`s and `1`s into finding a contiguous subarray with a sum of `0`. 

Each element is treated as `-1` if it is `0`, and `+1` if it is `1`. A running prefix sum tracks the cumulative total from the start of the array:
- If the prefix sum at index `i` is identical to the prefix sum previously seen at index `j` (where `j < i`), the elements between `j + 1` and `i` must sum to `0`. This means the subarray from index `j + 1` to `i` contains an equal number of `0`s and `1`s, with a length of `i - j`.
- To maximize the length, the code stores only the *first* (earliest) index where each prefix sum occurs.

Because an array of length $n$ can have a prefix sum ranging from $-n$ to $+n$, the algorithm uses a direct-mapped array `arr` of size $2n + 1$ instead of a hash table:
- Indexing is shifted by $+n$ so that negative sums map to valid positive array indices: `arr[sum + nums.length]`.
- All entries are initialized to a sentinel value (`Integer.MIN_VALUE` / `INT_MIN`) indicating that the sum has not yet been seen.
- `arr[nums.length]` (representing prefix sum `0`) is set to `-1` to handle cases where a valid balanced subarray starts at index `0`.

**Loop Invariant:**
At the end of iteration `i`, `maxLen` holds the maximum length of any balanced subarray found within `nums[0...i]`, and each visited entry `arr[S + n]` holds the earliest index where prefix sum `S` was achieved (or `-1` for the baseline sum `0`).

---

## Dry Run

Consider `nums = [0, 1, 0]` where `nums.length = 3`.
- Offset = `3`
- `arr` has size `2 * 3 + 1 = 7`, initialized to `MIN_VALUE`.
- Baseline: `arr[0 + 3] = arr[3] = -1`
- `maxLen = 0`, `sum = 0`

| Iteration `i` | `nums[i]` | Value added | `sum` | Lookup Index (`sum + 3`) | `arr[sum + 3]` before check | Condition `arr >= -1` | Action | `arr[sum + 3]` after | `maxLen` |
|:---:|:---:|:---:|:---:|:---:|:---:|:---:|:---:|:---:|:---:|
| Start | - | - | `0` | - | - | - | Initialize `arr[3] = -1` | `arr[3] = -1` | `0` |
| `0` | `0` | `-1` | `-1` | `2` | `MIN_VALUE` | False | First time seeing `-1`: `arr[2] = 0` | `arr[2] = 0` | `0` |
| `1` | `1` | `+1` | `0` | `3` | `-1` | True | Seen at `-1`: `maxLen = max(0, 1 - (-1))` | `arr[3] = -1` | `2` |
| `2` | `0` | `-1` | `-1` | `2` | `0` | True | Seen at `0`: `maxLen = max(2, 2 - 0)` | `arr[2] = 0` | `2` |

Result: `maxLen = 2`.

---

## Time Complexity

- **Initialization:** Allocating and filling the lookup array `arr` of size $2n + 1$ takes $O(n)$ time.
- **Iteration:** The loop runs $n$ times (where $n$ is the length of `nums`). Inside the loop, calculating `sum`, computing the shifted array index, array lookups, and updating `maxLen` are all $O(1)$ operations.
- **Total Time Complexity:** $O(n)$, which is linear with respect to the input size.

---

## Space Complexity

- **Lookup Array:** The auxiliary array `arr` requires $2n + 1$ integer entries to store indices for sums in the range $[-n, n]$, consuming $O(n)$ auxiliary space.
- **Scalar Variables:** Variables `maxLen`, `sum`, and `i` use $O(1)$ space.
- **Total Space Complexity:** $O(n)$.

---

## Algorithm Flowchart

```mermaid
flowchart TD
    Start["Start findMaxLength"] --> CheckEmpty{"nums is empty?"}
    CheckEmpty -- "Yes" --> RetZero["return 0"]
    CheckEmpty -- "No" --> Init["maxLen = 0<br>arr = array of size 2*n + 1 filled with MIN_VALUE<br>arr[n] = -1<br>sum = 0<br>i = 0"]
    Init --> LoopCond{"i < nums.length?"}
    LoopCond -- "No" --> ReturnMax["return maxLen"]
    LoopCond -- "Yes" --> UpdateSum["sum += (nums[i] == 0 ? -1 : 1)"]
    UpdateSum --> CheckSeen{"arr[sum + n] >= -1?"}
    CheckSeen -- "Yes" --> UpdateMax["maxLen = max(maxLen, i - arr[sum + n])"]
    CheckSeen -- "No" --> StoreIdx["arr[sum + n] = i"]
    UpdateMax --> Incr["i++"]
    StoreIdx --> Incr
    Incr --> LoopCond
```
<!-- explanation:end -->
