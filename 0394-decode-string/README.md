<h2><a href="https://leetcode.com/problems/decode-string/">394. Decode String</a></h2><h3>Medium</h3><hr><p>Given an encoded string, return its decoded string.</p>

<p>The encoding rule is: <code>k[encoded_string]</code>, where the <code>encoded_string</code> inside the square brackets is being repeated exactly <code>k</code> times. Note that <code>k</code> is guaranteed to be a positive integer.</p>

<p>You may assume that the input string is always valid; there are no extra white spaces, square brackets are well-formed, etc. Furthermore, you may assume that the original data does not contain any digits and that digits are only for those repeat numbers, <code>k</code>. For example, there will not be input like <code>3a</code> or <code>2[4]</code>.</p>

<p>The test cases are generated so that the length of the output will never exceed <code>10<sup>5</sup></code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;3[a]2[bc]&quot;
<strong>Output:</strong> &quot;aaabcbc&quot;
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;3[a2[c]]&quot;
<strong>Output:</strong> &quot;accaccacc&quot;
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;2[abc]3[cd]ef&quot;
<strong>Output:</strong> &quot;abcabccdcdcdef&quot;
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length &lt;= 30</code></li>
	<li><code>s</code> consists of lowercase English letters, digits, and square brackets <code>&#39;[]&#39;</code>.</li>
	<li><code>s</code> is guaranteed to be <strong>a valid</strong> input.</li>
	<li>All the integers in <code>s</code> are in the range <code>[1, 300]</code>.</li>
</ul>

<!-- explanation:start -->
## Approach

The approach uses recursion to parse the nested structure. Because substrings inside brackets `[...]` can themselves contain further bracketed expressions, each opening bracket `[` marks the beginning of a subproblem that has the exact same structure as the whole string.

A shared index `i` is maintained across all recursive calls to scan the input string linearly from left to right.
- Digits are converted into an integer `a`, building the repetition count.
- When an opening bracket `[` is encountered, the index `i` moves past it, and `decode` is called recursively. This child call processes the nested content and stops only when it encounters the matching closing bracket `]`.
- Upon returning from the recursive call, the decoded inner string `temp` is appended to the current level's accumulator `res` exactly `a` times, and `a` is reset to `0`.
- When a closing bracket `]` is encountered, the index `i` moves past it, and the current recursive call finishes by returning `res`.
- Standard characters (letters) are directly appended to `res`.

**Invariant:**
At any point during execution, the global index `i` points to the next unprocessed character in `s`. Each recursive invocation processes characters strictly within its bracket depth level, returning the fully decoded sequence for that level, with `i` positioned immediately after the corresponding closing bracket `]` (or at the end of `s`).

---

## Dry Run

Trace with input `s = "3[a2[c]]"`:

| Step | Call Depth | `i` (before) | `s[i]` | `a` | `res` | Action / Code Line |
|---|---|---|---|---|---|---|
| 1 | 1 | 0 | `'3'` | 0 &rarr; 3 | `""` | Digit parsed: `a = 3`, `i++` &rarr; 1 |
| 2 | 1 | 1 | `'['` | 3 | `""` | `i++` &rarr; 2, recursive call `decode(s)` |
| 3 | 2 | 2 | `'a'` | 0 | `""` &rarr; `"a"` | Letter parsed: `res` becomes `"a"`, `i++` &rarr; 3 |
| 4 | 2 | 3 | `'2'` | 0 &rarr; 2 | `"a"` | Digit parsed: `a = 2`, `i++` &rarr; 4 |
| 5 | 2 | 4 | `'['` | 2 | `"a"` | `i++` &rarr; 5, recursive call `decode(s)` |
| 6 | 3 | 5 | `'c'` | 0 | `""` &rarr; `"c"` | Letter parsed: `res` becomes `"c"`, `i++` &rarr; 6 |
| 7 | 3 | 6 | `']'` | 0 | `"c"` | `i++` &rarr; 7, returns `"c"` |
| 8 | 2 | 7 | - | 2 | `"a"` &rarr; `"acc"` | `temp = "c"`, append `temp` `a=2` times, `a = 0` |
| 9 | 2 | 7 | `']'` | 0 | `"acc"` | `i++` &rarr; 8, returns `"acc"` |
| 10 | 1 | 8 | - | 3 | `""` &rarr; `"accaccacc"` | `temp = "acc"`, append `temp` `a=3` times, `a = 0` |
| 11 | 1 | 8 | - | 0 | `"accaccacc"` | `i == s.length()`, loop ends, returns `"accaccacc"` |

---

## Time Complexity

- **Input Traversal:** Each character in the input string of length $N$ is visited once by the index `i` across all recursive calls, taking $O(N)$ operations.
- **Output Construction:** Let $L$ be the length of the fully decoded string. Every character in the output is appended and copied during the repetition loops. In the worst-case of deeply nested multipliers, characters are copied across levels proportional to their appearance in intermediate and final results.
- **Total Time Complexity:** $O(L)$, where $L$ is the total length of the decoded string (since $L \ge N$ in all valid expressions with decoding, and $L \le 10^5$).

---

## Space Complexity

- **Recursion Call Stack:** The recursion depth corresponds to the maximum nesting depth of the square brackets $D$. In the worst case, $D \le N$, requiring $O(D)$ stack frames.
- **Auxiliary String Storage:** Each call frame allocates a buffer `res` and receives a returned string `temp`. Across all active frames on the stack, the space used to hold intermediate strings is proportional to the size of the decoded segments, bounded by $O(L)$.
- **Total Space Complexity:** $O(D + L)$, where $D$ is the maximum bracket nesting depth and $L$ is the maximum length of the decoded string.

---

## Algorithm Flowchart

```mermaid
flowchart TD
    Start["Start decodeString(s)"] --> Init["Set i = 0"]
    Init --> CheckEmpty{"Is s empty?"}
    CheckEmpty -- "Yes" --> RetEmpty["Return empty string"]
    CheckEmpty -- "No" --> CallDecode["Call decode(s)"]
    
    CallDecode --> InitFrame["res = empty, a = 0"]
    InitFrame --> LoopCond{"i < s.length?"}
    
    LoopCond -- "No" --> ReturnRes["Return res"]
    LoopCond -- "Yes" --> CheckChar{"Evaluate s[i]"}
    
    CheckChar -- "Digit" --> ParseDigit["a = a * 10 + (s[i] - '0')<br/>i = i + 1"]
    ParseDigit --> LoopCond
    
    CheckChar -- "Letter" --> AppendChar["Append s[i] to res<br/>i = i + 1"]
    AppendChar --> LoopCond
    
    CheckChar -- "Open bracket [" --> OpenBracket["i = i + 1<br/>temp = decode(s)"]
    OpenBracket --> Multiply["Append temp to res a times<br/>a = 0"]
    Multiply --> LoopCond
    
    CheckChar -- "Close bracket ]" --> CloseBracket["i = i + 1"]
    CloseBracket --> ReturnRes
```
<!-- explanation:end -->
