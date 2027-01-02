<h2><a href="https://leetcode.com/problems/minimum-window-substring/">76. Minimum Window Substring</a></h2><h3>Hard</h3><hr><p>Given two strings <code>s</code> and <code>t</code> of lengths <code>m</code> and <code>n</code> respectively, return <em>the <strong>minimum window</strong></em> <span data-keyword="substring-nonempty"><strong><em>substring</em></strong></span><em> of </em><code>s</code><em> such that every character in </em><code>t</code><em> (<strong>including duplicates</strong>) is included in the window</em>. If there is no such substring, return <em>the empty string </em><code>&quot;&quot;</code>.</p>

<p>The testcases will be generated such that the answer is <strong>unique</strong>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;ADOBECODEBANC&quot;, t = &quot;ABC&quot;
<strong>Output:</strong> &quot;BANC&quot;
<strong>Explanation:</strong> The minimum window substring &quot;BANC&quot; includes &#39;A&#39;, &#39;B&#39;, and &#39;C&#39; from string t.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;a&quot;, t = &quot;a&quot;
<strong>Output:</strong> &quot;a&quot;
<strong>Explanation:</strong> The entire string s is the minimum window.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;a&quot;, t = &quot;aa&quot;
<strong>Output:</strong> &quot;&quot;
<strong>Explanation:</strong> Both &#39;a&#39;s from t must be included in the window.
Since the largest window of s only has one &#39;a&#39;, return empty string.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>m == s.length</code></li>
	<li><code>n == t.length</code></li>
	<li><code>1 &lt;= m, n &lt;= 10<sup>5</sup></code></li>
	<li><code>s</code> and <code>t</code> consist of uppercase and lowercase English letters.</li>
</ul>

<p>&nbsp;</p>
<p><strong>Follow up:</strong> Could you find an algorithm that runs in <code>O(m + n)</code> time?</p>

<!-- explanation:start -->
## Approach

The algorithm uses a sliding window (two-pointer) approach with a fixed-size ASCII frequency array of size 128 to track character needs.

1. **Base Case Check**: If `s` is empty, `t` is empty, or `s.length() < t.length()`, no valid window can exist, so the function returns `""`.
2. **Frequency Array Population**: The array stores the target frequency of each character in `t`. A positive value indicates that the character is still needed in the current window.
3. **Window Expansion (`end` pointer)**:
   - The `end` pointer expands the window to the right one character at a time.
   - For each character `s[end]`, the algorithm checks whether its count in the array is greater than `0`. If so, it contributes toward matching a character in `t`, so `count` (the number of remaining required characters) decreases by 1.
   - The frequency of that character in the array is then decremented (it may become negative, indicating a surplus of that character in the window).
4. **Window Shrinking (`start` pointer)**:
   - When `count == 0`, all characters of `t` are present within `s[start...end-1]`.
   - The algorithm updates `minLen` and `startIdx` if the current window length (`end - start`) is smaller than `minLen`.
   - The `start` pointer then advances to shrink the window from the left.
   - The frequency of `s[start]` in the array is checked before incrementing it: if it was `0`, removing this character causes the window to lose a required character from `t`, so `count` increases by 1, breaking the inner loop.
   - The frequency of that character is then incremented back.
5. **Result Extraction**: If `minLen` was updated, the substring starting at `startIdx` of length `minLen` is returned; otherwise, an empty string `""` is returned.

**Invariant**: 
At any point, `count` represents the total number of characters from `t` still required for the current window `[start, end)` to be valid. An array entry `arr[c] > 0` indicates `c` is still needed, `arr[c] == 0` indicates the exact required amount of `c` is in the window, and `arr[c] < 0` indicates a surplus of `c`. When `count == 0`, the current window contains every character from `t` with at least its required frequency.

---

## Dry Run

Trace with `s = "ADOBECODEBANC"` and `t = "ABC"`:
- Initial frequencies: `arr['A'] = 1`, `arr['B'] = 1`, `arr['C'] = 1`, all others `0`.
- Initial variables: `count = 3`, `start = 0`, `end = 0`, `minLen = ∞`, `startIdx = 0`.

| Step | `end` | `start` | Character processed | `arr[char]` before $\to$ after | `count` | `minLen` | `startIdx` | Action / Explanation |
|---|---|---|---|---|---|---|---|---|
| 1 | 0 $\to$ 1 | 0 | `s[0] = 'A'` | `arr['A']: 1 -> 0` | 2 | $\infty$ | 0 | 'A' was needed (`> 0`), `count` decrements |
| 2 | 1 $\to$ 2 | 0 | `s[1] = 'D'` | `arr['D']: 0 -> -1` | 2 | $\infty$ | 0 | 'D' not needed (`<= 0`) |
| 3 | 2 $\to$ 3 | 0 | `s[2] = 'O'` | `arr['O']: 0 -> -1` | 2 | $\infty$ | 0 | 'O' not needed (`<= 0`) |
| 4 | 3 $\to$ 4 | 0 | `s[3] = 'B'` | `arr['B']: 1 -> 0` | 1 | $\infty$ | 0 | 'B' was needed (`> 0`), `count` decrements |
| 5 | 4 $\to$ 5 | 0 | `s[4] = 'E'` | `arr['E']: 0 -> -1` | 1 | $\infty$ | 0 | 'E' not needed (`<= 0`) |
| 6 | 5 $\to$ 6 | 0 | `s[5] = 'C'` | `arr['C']: 1 -> 0` | 0 | $\infty$ | 0 | 'C' was needed (`> 0`), `count` decrements |
| 7 | 6 | 0 $\to$ 1 | `s[0] = 'A'` | `arr['A']: 0 -> 1` | 1 | 6 | 0 | `count == 0`: `minLen = 6 - 0 = 6`, `startIdx = 0`. 'A' was needed (`== 0`), `count` increments |
| 8 | 6 $\to$ 7 | 1 | `s[6] = 'O'` | `arr['O']: -1 -> -2` | 1 | 6 | 0 | 'O' not needed |
| 9 | 7 $\to$ 8 | 1 | `s[7] = 'D'` | `arr['D']: -1 -> -2` | 1 | 6 | 0 | 'D' not needed |
| 10 | 8 $\to$ 9 | 1 | `s[8] = 'E'` | `arr['E']: -1 -> -2` | 1 | 6 | 0 | 'E' not needed |
| 11 | 9 $\to$ 10 | 1 | `s[9] = 'B'` | `arr['B']: 0 -> -1` | 1 | 6 | 0 | Extra 'B' |
| 12 | 10 $\to$ 11 | 1 | `s[10] = 'A'` | `arr['A']: 1 -> 0` | 0 | 6 | 0 | 'A' was needed (`> 0`), `count` decrements |
| 13 | 11 | 1 $\to$ 2 | `s[1] = 'D'` | `arr['D']: -2 -> -1` | 0 | 6 | 0 | `count == 0`: length 10 $\ge$ 6. 'D' had surplus (`!= 0`) |
| 14 | 11 | 2 $\to$ 3 | `s[2] = 'O'` | `arr['O']: -2 -> -1` | 0 | 6 | 0 | `count == 0`: length 9 $\ge$ 6. 'O' had surplus (`!= 0`) |
| 15 | 11 | 3 $\to$ 4 | `s[3] = 'B'` | `arr['B']: -1 -> 0` | 0 | 6 | 0 | `count == 0`: length 8 $\ge$ 6. 'B' had surplus (`!= 0`) |
| 16 | 11 | 4 $\to$ 5 | `s[4] = 'E'` | `arr['E']: -2 -> -1` | 0 | 6 | 0 | `count == 0`: length 7 $\ge$ 6. 'E' had surplus (`!= 0`) |
| 17 | 11 | 5 $\to$ 6 | `s[5] = 'C'` | `arr['C']: 0 -> 1` | 1 | 6 | 0 | `count == 0`: length 6 $\ge$ 6. 'C' was needed (`== 0`), `count` increments |
| 18 | 11 $\to$ 12 | 6 | `s[11] = 'N'` | `arr['N']: 0 -> -1` | 1 | 6 | 0 | 'N' not needed |
| 19 | 12 $\to$ 13 | 6 | `s[12] = 'C'` | `arr['C']: 1 -> 0` | 0 | 6 | 0 | 'C' was needed (`> 0`), `count` decrements |
| 20 | 13 | 6 $\to$ 7 | `s[6] = 'O'` | `arr['O']: -1 -> 0` | 0 | 6 | 0 | `count == 0`: length 7 $\ge$ 6. 'O' had surplus (`!= 0`) |
| 21 | 13 | 7 $\to$ 8 | `s[7] = 'D'` | `arr['D']: -1 -> 0` | 0 | 6 | 0 | `count == 0`: length 6 $\ge$ 6. 'D' had surplus (`!= 0`) |
| 22 | 13 | 8 $\to$ 9 | `s[8] = 'E'` | `arr['E']: -1 -> 0` | 0 | 6 | 0 | `count == 0`: length 5 < 6: `minLen = 5`, `startIdx = 8`. 'E' had surplus (`!= 0`) |
| 23 | 13 | 9 $\to$ 10 | `s[9] = 'B'` | `arr['B']: 0 -> 1` | 1 | 4 | 9 | `count == 0`: length 4 < 5: `minLen = 4`, `startIdx = 9`. 'B' was needed (`== 0`), `count` increments |

Final result: substring from index 9 with length 4 is `"BANC"`.

---

## Time Complexity

- **Initial Check and Frequency Population**: Checking lengths takes $O(1)$ time. Iterating through $t$ of length $n$ to populate the frequency array takes $O(n)$ time.
- **Two-Pointer Traversal**:
  - The pointer `end` starts at `0` and increments by 1 in each outer loop step until it reaches $m$ (`s.length()`), taking at most $m$ steps.
  - The pointer `start` starts at `0` and only increments inside the inner `while` loop. Across the entire execution of the algorithm, `start` never decreases and can advance at most $m$ times.
  - Thus, the inner loop executes at most $m$ times in total across all outer loop iterations.
- **Substring Creation**: Slicing the minimum window of length at most $m$ takes $O(m)$ time.
- **Total Time Complexity**: $O(m + n)$, where $m = s.\text{length}()$ and $n = t.\text{length}()$.

---

## Space Complexity

- **Frequency Array**: The array `arr` (or vector `v`) has a fixed size of 128 to represent ASCII characters. This size does not scale with the lengths of $s$ or $t$, requiring $O(1)$ auxiliary space.
- **Pointers and Tracking Variables**: Variables `count`, `start`, `end`, `minLen`, and `startIdx` use $O(1)$ auxiliary space.
- **Total Auxiliary Space Complexity**: $O(1)$ auxiliary space (excluding the space needed to store the returned substring).

---

## Algorithm Flowchart

```mermaid
flowchart TD
    A["Start minWindow(s, t)"] --> B{"Is s empty, t empty, or s.length < t.length?"}
    B -- "Yes" --> C["Return empty string"]
    B -- "No" --> D["Initialize arr of size 128 to 0, count = t.length, start = 0, end = 0, minLen = MAX, startIdx = 0"]
    D --> E["Count character frequencies of t in arr"]
    E --> F{"end < s.length?"}
    F -- "Yes" --> G{"arr[s[end]] > 0?"}
    G -- "Yes" --> H["count = count - 1"]
    G -- "No" --> I["arr[s[end]] = arr[s[end]] - 1, end = end + 1"]
    H --> I
    I --> J{"count == 0?"}
    J -- "Yes" --> K{"end - start < minLen?"}
    K -- "Yes" --> L["startIdx = start, minLen = end - start"]
    K -- "No" --> M{"arr[s[start]] == 0?"}
    L --> M
    M -- "Yes" --> N["count = count + 1"]
    M -- "No" --> O["arr[s[start]] = arr[s[start]] + 1, start = start + 1"]
    N --> O
    O --> J
    J -- "No" --> F
    F -- "No" --> P{"minLen == MAX?"}
    P -- "Yes" --> Q["Return empty string"]
    P -- "No" --> R["Return substring from startIdx of length minLen"]
```
<!-- explanation:end -->
