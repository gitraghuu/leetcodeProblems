<h2><a href="https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/">1456. Maximum Number of Vowels in a Substring of Given Length</a></h2><h3>Medium</h3><hr><p>Given a string <code>s</code> and an integer <code>k</code>, return <em>the maximum number of vowel letters in any substring of </em><code>s</code><em> with length </em><code>k</code>.</p>

<p><strong>Vowel letters</strong> in English are <code>&#39;a&#39;</code>, <code>&#39;e&#39;</code>, <code>&#39;i&#39;</code>, <code>&#39;o&#39;</code>, and <code>&#39;u&#39;</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;abciiidef&quot;, k = 3
<strong>Output:</strong> 3
<strong>Explanation:</strong> The substring &quot;iii&quot; contains 3 vowel letters.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;aeiou&quot;, k = 2
<strong>Output:</strong> 2
<strong>Explanation:</strong> Any substring of length 2 contains 2 vowels.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> s = &quot;leetcode&quot;, k = 3
<strong>Output:</strong> 2
<strong>Explanation:</strong> &quot;lee&quot;, &quot;eet&quot; and &quot;ode&quot; contain 2 vowels.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length &lt;= 10<sup>5</sup></code></li>
	<li><code>s</code> consists of lowercase English letters.</li>
	<li><code>1 &lt;= k &lt;= s.length</code></li>
</ul>

<!-- explanation:start -->
## Approach

The algorithm uses a fixed-size sliding window of length `k` across the string `s`. 

1. A helper function `isVowel` checks if a given character is one of `'a'`, `'e'`, `'i'`, `'o'`, or `'u'`.
2. Three integer variables are maintained:
   - `maxV`: stores the maximum number of vowels found in any window of size `k`.
   - `left`: marks the start index of the sliding window.
   - `vowel`: tracks the count of vowels currently inside the window `s[left...right]`.
3. A `right` pointer iterates through the string from index `0` to `s.length() - 1`:
   - If the character at `right` is a vowel, `vowel` is incremented.
   - Once the window size `(right - left + 1)` reaches `k`:
     - `maxV` is updated with `max(maxV, vowel)`.
     - If the character leaving the window at index `left` is a vowel, `vowel` is decremented.
     - `left` is incremented to slide the window forward by one position for the next iteration.
4. After the loop completes, `maxV` is returned.

**Why it works and Invariant:**
- **Loop Invariant:** At the start of the check `(right - left + 1) == k`, `vowel` accurately holds the number of vowel characters present in the substring `s[left...right]`.
- When the window reaches size `k`, updating `maxV` ensures that every valid contiguous block of length `k` is considered. Immediately discarding `s[left]` and incrementing `left` restores the window length to `k - 1` before the next iteration expands it back to `k` with `right + 1`. This processes all substrings of length `k` in a single pass without re-counting shared elements.

## Dry Run

Consider `s = "abciiidef"` and `k = 3`.

Initial state: `maxV = 0`, `left = 0`, `vowel = 0`.

| `right` | `s[right]` | `isVowel(s[right])` | `vowel` (after add) | `right - left + 1` | Window == `k`? | `maxV` | `s[left]` | `isVowel(s[left])` | `vowel` (after slide) | `left` |
|:---:|:---:|:---:|:---:|:---:|:---:|:---:|:---:|:---:|:---:|:---:|
| `0` | `'a'` | true | `1` | `1` | No | `0` | - | - | `1` | `0` |
| `1` | `'b'` | false | `1` | `2` | No | `0` | - | - | `1` | `0` |
| `2` | `'c'` | false | `1` | `3` | Yes | `1` | `'a'` | true | `0` | `1` |
| `3` | `'i'` | true | `1` | `3` | Yes | `1` | `'b'` | false | `1` | `2` |
| `4` | `'i'` | true | `2` | `3` | Yes | `2` | `'c'` | false | `2` | `3` |
| `5` | `'i'` | true | `3` | `3` | Yes | `3` | `'i'` | true | `2` | `4` |
| `6` | `'d'` | false | `2` | `3` | Yes | `3` | `'i'` | true | `1` | `5` |
| `7` | `'e'` | true | `2` | `3` | Yes | `3` | `'i'` | true | `1` | `6` |
| `8` | `'f'` | false | `1` | `3` | Yes | `3` | `'d'` | false | `1` | `7` |

Loop terminates because `right` reaches `s.length()`. Output returned is `3`.

## Time Complexity

- **$O(N)$**, where $N$ is the length of string `s`.
  - The `right` pointer iterates through the string from `0` to $N - 1$, executing exactly $N$ iterations.
  - In each iteration, `isVowel` performs at most 5 character comparisons, running in $O(1)$ time.
  - Window comparisons, `max` computations, and increment/decrement operations run in $O(1)$ time.
  - Therefore, the total time is bounded linearly by the string length.

## Space Complexity

- **$O(1)$** auxiliary space.
  - The algorithm uses a fixed number of integer variables: `maxV`, `left`, `vowel`, and the loop variable `right`.
  - No dynamic memory, auxiliary arrays, or recursive call stacks are allocated.

## Algorithm Flowchart

```mermaid
flowchart TD
    A["Start maxVowels(s, k)"] --> B["Initialize maxV = 0, left = 0, vowel = 0, right = 0"]
    B --> C{"right < s.length()?"}
    C -->|No| J["Return maxV"]
    C -->|Yes| D{"isVowel(s[right])?"}
    D -->|Yes| E["vowel = vowel + 1"]
    D -->|No| F{"(right - left + 1) == k?"}
    E --> F
    F -->|Yes| G["maxV = max(maxV, vowel)"]
    G --> H{"isVowel(s[left])?"}
    H -->|Yes| I1["vowel = vowel - 1"]
    H -->|No| I2["left = left + 1"]
    I1 --> I2
    I2 --> K["right = right + 1"]
    F -->|No| K
    K --> C
```
<!-- explanation:end -->
