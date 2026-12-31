<h2><a href="https://leetcode.com/problems/isomorphic-strings/">205. Isomorphic Strings</a></h2><h3>Easy</h3><hr><p>Given two strings <code>s</code> and <code>t</code>, <em>determine if they are isomorphic</em>.</p>

<p>Two strings <code>s</code> and <code>t</code> are isomorphic if the characters in <code>s</code> can be replaced to get <code>t</code>.</p>

<p>All occurrences of a character must be replaced with another character while preserving the order of characters. No two characters may map to the same character, but a character may map to itself.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;egg&quot;, t = &quot;add&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">true</span></p>

<p><strong>Explanation:</strong></p>

<p>The strings <code>s</code> and <code>t</code> can be made identical by:</p>

<ul>
	<li>Mapping <code>&#39;e&#39;</code> to <code>&#39;a&#39;</code>.</li>
	<li>Mapping <code>&#39;g&#39;</code> to <code>&#39;d&#39;</code>.</li>
</ul>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;f11&quot;, t = &quot;b23&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">false</span></p>

<p><strong>Explanation:</strong></p>

<p>The strings <code>s</code> and <code>t</code> can not be made identical as <code>&#39;1&#39;</code> needs to be mapped to both <code>&#39;2&#39;</code> and <code>&#39;3&#39;</code>.</p>
</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;paper&quot;, t = &quot;title&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">true</span></p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length &lt;= 5 * 10<sup>4</sup></code></li>
	<li><code>t.length == s.length</code></li>
	<li><code>s</code> and <code>t</code> consist of any valid ascii character.</li>
</ul>

<!-- explanation:start -->
## Approach
The solution uses two integer arrays, `idxS` and `idxT`, of size 200 (to cover all ASCII characters). These arrays serve as a mapping table. The algorithm iterates through both strings simultaneously. For each index `i`, it checks if the current character in `s` has been mapped to a different index in `t` than the current character in `t` has been mapped to in `s`. If a mismatch is found, the strings are not isomorphic, and the function returns `false`. If no mismatch is found, the algorithm records the current index (1-based) for both characters, effectively storing the first occurrence of each character.

## Dry Run (Example 1)
**Input:** `s = "egg"`, `t = "add"`

1.  **Initialize:** `idxS = [0, ...]`, `idxT = [0, ...]`
2.  **Iteration 1 (i=0):**
    *   `s[0]` is `'e'`, `t[0]` is `'a'`.
    *   `idxS['e']` is 0. `idxT['a']` is 0.
    *   Check: `0 == 0` (True).
    *   Update: `idxS['e'] = 0 + 1 = 1`, `idxT['a'] = 0 + 1 = 1`.
3.  **Iteration 2 (i=1):**
    *   `s[1]` is `'g'`, `t[1]` is `'d'`.
    *   `idxS['g']` is 0. `idxT['d']` is 0.
    *   Check: `0 == 0` (True).
    *   Update: `idxS['g'] = 1 + 1 = 2`, `idxT['d'] = 1 + 1 = 2`.
4.  **Iteration 3 (i=2):**
    *   `s[2]` is `'g'`, `t[2]` is `'d'`.
    *   `idxS['g']` is 2. `idxT['d']` is 2.
    *   Check: `2 == 2` (True).
    *   Update: `idxS['g'] = 2 + 1 = 3`, `idxT['d'] = 2 + 1 = 3`.
5.  **Result:** All checks passed. Returns `true`.

## Time Complexity
**O(N)**, where N is the length of the string. The algorithm performs a single pass through the string of length N.

## Space Complexity
**O(1)**. The space used by the `idxS` and `idxT` arrays is constant (size 200) regardless of the input string length.

## Bug or Inefficiency
**Inefficiency:**
The code uses 1-based indexing (`i + 1`) to store the positions of characters. While this logic works to ensure that two characters map to the same index, it is not strictly necessary. A simpler approach would be to use 0-based indexing (`i`) or simply store `1` (a constant) to indicate that a mapping has occurred. The current implementation performs unnecessary integer addition (`i + 1`) during every iteration, which adds a minor constant overhead.

## Algorithm Flowchart

```mermaid
flowchart TD
    A["Start"] --> B["Check if s.length != t.length"]
    B -- Not Equal --> C["Return false"]
    B -- Equal --> D["Initialize idxS and idxT arrays to 0"]
    D --> E["For i from 0 to n-1"]
    E --> F["Check if idxS[s[i]] != idxT[t[i]]"]
    F -- Not Equal --> G["Return false"]
    F -- Equal --> H["Update idxS[s[i]] = i + 1"]
    H --> I["Update idxT[t[i]] = i + 1"]
    I --> J["End of loop"]
    J --> K["Return true"]
    G --> L["End"]
    C --> L
    K --> L
```
<!-- explanation:end -->
