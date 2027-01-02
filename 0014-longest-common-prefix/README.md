<h2><a href="https://leetcode.com/problems/longest-common-prefix/">14. Longest Common Prefix</a></h2><h3>Easy</h3><hr><p>Write a function to find the longest common prefix string amongst an array of strings.</p>

<p>If there is no common prefix, return an empty string <code>&quot;&quot;</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> strs = [&quot;flower&quot;,&quot;flow&quot;,&quot;flight&quot;]
<strong>Output:</strong> &quot;fl&quot;
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> strs = [&quot;dog&quot;,&quot;racecar&quot;,&quot;car&quot;]
<strong>Output:</strong> &quot;&quot;
<strong>Explanation:</strong> There is no common prefix among the input strings.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= strs.length &lt;= 200</code></li>
	<li><code>0 &lt;= strs[i].length &lt;= 200</code></li>
	<li><code>strs[i]</code> consists of only lowercase English letters if it is non-empty.</li>
</ul>

<!-- explanation:start -->
## Approach

The algorithm sorts the array of strings in lexicographical (alphabetical) order. In a lexicographically sorted array, the string at the first position (`strs[0]`) and the string at the last position (`strs[n - 1]`) have the largest discrepancy in characters. 

Because of the sorting order, any common prefix shared by the first string and the last string must also be shared by all intermediate strings. The algorithm sets `f = strs[0]` and `l = strs[n - 1]`, then compares them character by character up to the length of the shorter string. Matching characters are appended to the result string `ans`. The comparison stops as soon as a mismatch is detected, returning the accumulated prefix.

**Invariant:** At the start of iteration `i`, `ans` contains the exact common prefix of `f[0...i-1]` and `l[0...i-1]`. Because the array is sorted, this prefix is also guaranteed to be a prefix of every string `strs[k]` for all `0 <= k < n`.

## Dry Run

Input: `strs = ["flower", "flow", "flight"]`

After sorting: `strs = ["flight", "flow", "flower"]`  
`n = 3`, `f = "flight"`, `l = "flower"`  
`Math.min(f.length(), l.length()) = Math.min(6, 6) = 6`

| Step | `i` | `f[i]` | `l[i]` | `f[i] != l[i]` | Action | `ans` |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | - | - | - | - | Initialize `ans = ""` | `""` |
| 2 | `0` | `'f'` | `'f'` | `false` | Append `f[0]` | `"f"` |
| 3 | `1` | `'l'` | `'l'` | `false` | Append `f[1]` | `"fl"` |
| 4 | `2` | `'i'` | `'o'` | `true` | Condition met, return `ans` | `"fl"` |

Final returned value: `"fl"`

## Time Complexity

Let $N$ be the number of strings in `strs`, and $M$ be the maximum length of a string in `strs`.

- **Sorting:** Comparing two strings takes $O(M)$ time. Sorting an array of $N$ strings takes $O(M \cdot N \log N)$ comparisons and operations.
- **Comparison loop:** The loop runs at most $\min(\text{length}(f), \text{length}(l)) \le M$ times. Each iteration performs an $O(1)$ character comparison and append operation, taking $O(M)$ time.
- **Total Time Complexity:** $O(M \cdot N \log N)$

## Space Complexity

- **Result Storage (`ans`):** Stores the common prefix, which takes $O(M)$ space in the worst case (where the prefix is the entire string).
- **Sorting Memory:** The auxiliary space used during sorting depends on the platform:
  - In C++, `std::sort` uses $O(\log N)$ auxiliary stack space.
  - In Java, `Arrays.sort` for reference types uses $O(N)$ auxiliary space for Timsort.
- **Total Auxiliary Space:** $O(M + \log N)$ in C++ and $O(M + N)$ in Java.

## Algorithm Flowchart

```mermaid
flowchart TD
    A["Start: Receive strs"] --> B{"Is strs empty?"}
    B -- "Yes" --> C["Return empty string"]
    B -- "No" --> D["Initialize ans as empty"]
    D --> E["Sort strs lexicographically"]
    E --> F["Set n = strs.length, f = strs[0], l = strs[n - 1], i = 0"]
    F --> G{"i < min(length of f, length of l)?"}
    G -- "No" --> H["Return ans"]
    G -- "Yes" --> I{"f[i] != l[i]?"}
    I -- "Yes" --> J["Return ans"]
    I -- "No" --> K["Append f[i] to ans"]
    K --> L["Increment i by 1"]
    L --> G
```
<!-- explanation:end -->
