<h2><a href="https://leetcode.com/problems/largest-number/">179. Largest Number</a></h2><h3>Medium</h3><hr><p>Given a list of non-negative integers <code>nums</code>, arrange them such that they form the largest number and return it.</p>

<p>Since the result may be very large, so you need to return a string instead of an integer.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> nums = [10,2]
<strong>Output:</strong> &quot;210&quot;
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> nums = [3,30,34,5,9]
<strong>Output:</strong> &quot;9534330&quot;
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 100</code></li>
	<li><code>0 &lt;= nums[i] &lt;= 10<sup>9</sup></code></li>
</ul>

<!-- explanation:start -->
## Approach
The algorithm transforms the numbers into strings, sorts them using a custom comparator, and concatenates them to form the largest possible number. Both the C++ and Java implementations share the exact same logic and data structures.

1. **Conversion**: Each integer in `nums` is converted to its string representation and stored in an array/vector `arr`.
2. **Custom Sorting**: Standard numerical or lexicographical sorting does not work directly (e.g., `"30"` is lexicographically greater than `"3"`, but `"330"` is greater than `"303"`). To determine whether string `a` should precede string `b`, we compare the two possible concatenated orders: `a + b` and `b + a`. 
   - If `a + b > b + a`, then `a` must come before `b`.
   - The code sorts in descending order using `(b + a) < (a + b)` in C++ and `(b + a).compareTo(a + b)` in Java.
3. **Leading Zero Edge Case**: If the largest element after sorting is `"0"`, all elements must be `"0"` (since no negative numbers exist). Concatenating them would yield `"00...0"`, so the code immediately returns `"0"`.
4. **Concatenation**: The strings in `arr` are concatenated sequentially into the final result string.

**Why it works and Invariant**:
The comparison relation defined by $a \succ b \iff a + b > b + a$ is a total preorder over strings of digits (it satisfies reflexivity, totality, and transitivity). By sorting with this comparator, the algorithm establishes the following invariant:
- **Invariant**: For any index $i < j$, the sub-permutation with `arr[i]` appearing before `arr[j]` produces a concatenated result that is greater than or equal to the result with `arr[j]` appearing before `arr[i]`. Because the relation is transitive, sorting the whole array guarantees the globally optimal concatenation.

## Dry Run

Input: `nums = [3, 30, 34, 5, 9]`

| Step | Action / Line | `arr` state | Comparator Decisions / Comparisons | `res` / `sb` | Return Value |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | Convert `nums` to `arr` | `["3", "30", "34", "5", "9"]` | - | `""` | - |
| 2 | Sort `arr` | `["9", "5", "34", "3", "30"]` | `"95" > "59"`, `"534" > "345"`, `"343" > "334"`, `"330" > "033"`, etc. | `""` | - |
| 3 | Check `arr[0] == "0"` | `["9", "5", "34", "3", "30"]` | `arr[0]` is `"9" != "0"` (condition is false) | `""` | - |
| 4 | Append `arr[0]` | `["9", "5", "34", "3", "30"]` | - | `"9"` | - |
| 5 | Append `arr[1]` | `["9", "5", "34", "3", "30"]` | - | `"95"` | - |
| 6 | Append `arr[2]` | `["9", "5", "34", "3", "30"]` | - | `"9534"` | - |
| 7 | Append `arr[3]` | `["9", "5", "34", "3", "30"]` | - | `"95343"` | - |
| 8 | Append `arr[4]` | `["9", "5", "34", "3", "30"]` | - | `"9534330"` | - |
| 9 | Return result | `["9", "5", "34", "3", "30"]` | - | `"9534330"` | `"9534330"` |

## Time Complexity
Let $N$ be the number of elements in `nums` and $K$ be the maximum number of digits of any integer in `nums` (here $K \le 10$ since $nums[i] \le 10^9$).

- **String Conversion**: Converting $N$ integers to strings takes $O(N \cdot K)$ time.
- **Sorting**: The sorting algorithm makes $O(N \log N)$ comparisons. Each comparison concatenates two strings of length at most $K$ to form strings of length $2K$ and compares them, which takes $O(K)$ time. Total sorting time is $O(K \cdot N \log N)$.
- **Concatenation**: Appending all $N$ strings of length up to $K$ takes $O(N \cdot K)$ time.
- **Total Time Complexity**: $O(K \cdot N \log N)$. Since $K$ is bounded by a small constant ($K \le 10$), this is effectively $O(N \log N)$.

## Space Complexity
- **String Array (`arr`)**: Storing $N$ strings, each having up to $K$ characters, requires $O(N \cdot K)$ auxiliary space.
- **Sorting Space**: The sorting routine (`std::sort` or `Arrays.sort`) takes $O(\log N)$ to $O(N)$ auxiliary stack/buffer space. Temporary strings created during concatenation inside the comparator take $O(K)$ space per comparison.
- **Output String / StringBuilder**: Storing the accumulated result string takes $O(N \cdot K)$ space.
- **Total Space Complexity**: $O(N \cdot K)$ auxiliary space, which simplifies to $O(N)$ auxiliary space given $K$ is bounded by a constant.

## Algorithm Flowchart

```mermaid
flowchart TD
    A["Start largestNumber(nums)"] --> B{"nums is empty?"}
    B -- "Yes" --> C["Return empty string"]
    B -- "No" --> D["Initialize arr"]
    D --> E["Loop i from 0 to nums.length - 1"]
    E --> F{"i < nums.length?"}
    F -- "Yes" --> G["arr[i] = toString(nums[i])"]
    G --> H["i = i + 1"]
    H --> F
    F -- "No" --> I["Sort arr with comparator: (b + a) vs (a + b)"]
    I --> J{"arr[0] == '0'?"}
    J -- "Yes" --> K["Return '0'"]
    J -- "No" --> L["Initialize empty result container"]
    L --> M["Loop j from 0 to arr.length - 1"]
    M --> N{"j < arr.length?"}
    N -- "Yes" --> O["Append arr[j] to result"]
    O --> P["j = j + 1"]
    P --> N
    N -- "No" --> Q["Return result"]
```
<!-- explanation:end -->
