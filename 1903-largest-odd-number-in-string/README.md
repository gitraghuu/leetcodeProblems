<h2><a href="https://leetcode.com/problems/largest-odd-number-in-string/">1903. Largest Odd Number in String</a></h2><h3>Easy</h3><hr><p>You are given a string <code>num</code>, representing a large integer. Return <em>the <strong>largest-valued odd</strong> integer (as a string) that is a <strong>non-empty substring</strong> of </em><code>num</code><em>, or an empty string </em><code>&quot;&quot;</code><em> if no odd integer exists</em>.</p>

<p>A <strong>substring</strong> is a contiguous sequence of characters within a string.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> num = &quot;52&quot;
<strong>Output:</strong> &quot;5&quot;
<strong>Explanation:</strong> The only non-empty substrings are &quot;5&quot;, &quot;2&quot;, and &quot;52&quot;. &quot;5&quot; is the only odd number.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> num = &quot;4206&quot;
<strong>Output:</strong> &quot;&quot;
<strong>Explanation:</strong> There are no odd numbers in &quot;4206&quot;.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> num = &quot;35427&quot;
<strong>Output:</strong> &quot;35427&quot;
<strong>Explanation:</strong> &quot;35427&quot; is already an odd number.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= num.length &lt;= 10<sup>5</sup></code></li>
	<li><code>num</code> only consists of digits and does not contain any leading zeros.</li>
</ul>

<!-- explanation:start -->
## Approach

A number represented in base 10 is odd if and only if its least significant (rightmost) digit is odd. Because the string contains no leading zeros, any prefix of `num` is strictly larger in value than any of its proper sub-segments of shorter length. Therefore, the largest odd-valued substring must begin at index `0` and extend to the rightmost odd digit in `num`.

The algorithm first checks if the very last character of `num` is odd; if it is, the entire string `num` is already the largest odd number and is returned immediately. Otherwise, the algorithm initializes a pointer `i` at the end of the string and scans backward toward the beginning. At each step, it checks the parity of the character at `i` (by checking its ASCII code modulo 2). The first odd digit encountered from the right marks the end of the largest odd prefix. The algorithm returns the substring from index `0` up to and including index `i`. If the loop finishes without finding any odd digit, it returns an empty string `""`.

**Loop Invariant:** At the start of each iteration of the `while` loop at index `i`, every digit in the range `num[i + 1 ... num.length() - 1]` is an even digit.

## Dry Run

Trace for input: `num = "3542"`

| Step | `i` | `num[i]` | `n` (ASCII) | `n % 2 == 1` | Action | Return Value |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | - | `'2'` (last char) | 50 | False | Last char is even, proceed to loop initialization | - |
| 2 | 3 | `'2'` | 50 | False | Decrement `i` to 2 | - |
| 3 | 2 | `'4'` | 52 | False | Decrement `i` to 1 | - |
| 4 | 1 | `'5'` | 53 | True | Odd digit found; extract substring `[0, 1 + 1)` | `"35"` |

## Time Complexity

- **Initial Check:** Checking the parity of the last character takes $O(1)$ time.
- **Scanning Loop:** The loop runs at most $N$ times in the worst case (where $N$ is the length of `num`), performing $O(1)$ arithmetic and comparison operations per character.
- **Substring Creation:** Creating the resulting substring of length $k$ (where $1 \le k \le N$) takes $O(k)$ time.
- **Total Time Complexity:** $O(N)$, where $N$ is the length of the string `num`.

## Space Complexity

- **Auxiliary Space:** The algorithm only uses an integer index `i` and an integer variable `n`, requiring $O(1)$ extra space beyond the memory needed to store the returned substring.
- **Total Space Complexity:** $O(1)$ auxiliary space (or $O(N)$ if the output substring is counted).

## Algorithm Flowchart

```mermaid
flowchart TD
    A["Start"] --> B{"Is num empty?"}
    B -- "Yes" --> C["Return empty string"]
    B -- "No" --> D{"Is last character odd?"}
    D -- "Yes" --> E["Return num"]
    D -- "No" --> F["Set i = num.length - 1"]
    F --> G{"Is i >= 0?"}
    G -- "Yes" --> H["Set n = num[i]"]
    H --> I{"Is n % 2 == 1?"}
    I -- "Yes" --> J["Return substring from 0 to i + 1"]
    I -- "No" --> K["Decrement i by 1"]
    K --> G
    G -- "No" --> L["Return empty string"]
```
<!-- explanation:end -->
