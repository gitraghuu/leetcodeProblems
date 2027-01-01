<h2><a href="https://leetcode.com/problems/remove-k-digits/">402. Remove K Digits</a></h2><h3>Medium</h3><hr><p>Given string num representing a non-negative integer <code>num</code>, and an integer <code>k</code>, return <em>the smallest possible integer after removing</em> <code>k</code> <em>digits from</em> <code>num</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> num = &quot;1432219&quot;, k = 3
<strong>Output:</strong> &quot;1219&quot;
<strong>Explanation:</strong> Remove the three digits 4, 3, and 2 to form the new number 1219 which is the smallest.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> num = &quot;10200&quot;, k = 1
<strong>Output:</strong> &quot;200&quot;
<strong>Explanation:</strong> Remove the leading 1 and the number is 200. Note that the output must not contain leading zeroes.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> num = &quot;10&quot;, k = 2
<strong>Output:</strong> &quot;0&quot;
<strong>Explanation:</strong> Remove all the digits from the number and it is left with nothing which is 0.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= k &lt;= num.length &lt;= 10<sup>5</sup></code></li>
	<li><code>num</code> consists of only digits.</li>
	<li><code>num</code> does not have any leading zeros except for the zero itself.</li>
</ul>

<!-- explanation:start -->
## C++ Solution

### Approach
The algorithm uses a greedy strategy with a `deque` (acting as a stack) to build the smallest possible number by removing `k` digits. We iterate through each digit of the input string. For each digit, we remove digits from the back of the deque that are larger than the current digit, as long as we still have removals left (`k > 0`). This ensures the digits in the deque remain in non‑decreasing order from front to back, yielding the smallest possible prefix. After processing all digits, if removals remain (`k > 0`), we remove from the back of the deque (since the remaining digits are in non‑decreasing order, removing from the end gives the smallest number). Finally, we construct the result string from the deque, skipping any leading zeros. If the result is empty, we return `"0"`.

### Dry Run (num = "1432219", k = 3)
| Step | ch | Deque (front → back) | k | Action |
|------|----|----------------------|---|--------|
| 1    | '1' | `['1']`              | 3 | push |
| 2    | '4' | `['1','4']`          | 3 | push (1 ≤ 4) |
| 3    | '3' | `['1','3']`          | 2 | pop '4' (4 > 3), push '3' |
| 4    | '2' | `['1','2']`          | 1 | pop '3' (3 > 2), push '2' |
| 5    | '2' | `['1','2','2']`      | 1 | push (2 ≤ 2) |
| 6    | '1' | `['1','2','1']`      | 0 | pop '2' (2 > 1), push '1' |
| 7    | '9' | `['1','2','1','9']`  | 0 | push |
After loop: k = 0, no further removal. Build result → `"1219"`.

### Time Complexity
**O(n)** where n = `num.length()`. Each digit is pushed and popped at most once.

### Space Complexity
**O(n)** for the deque.

### Bugs / Inefficiencies
- No bugs; the code correctly handles all constraints.
- Minor inefficiency: `deque<char>` has slightly more overhead than a `string` or `vector<char>` used as a stack, but asymptotic complexity is unchanged.

## Java Solution

### Approach
Identical to the C++ version: a greedy algorithm using an `ArrayDeque<Character>` to maintain a monotonically increasing sequence of digits. The steps are exactly the same.

### Dry Run (num = "1432219", k = 3)
Same step‑by‑step execution as the C++ dry run, using `ArrayDeque` operations (`peekLast`, `pollLast`, `addLast`).

### Time Complexity
**O(n)** where n = `num.length()`.

### Space Complexity
**O(n)** for the deque.

### Bugs / Inefficiencies
- No bugs. `ArrayDeque<Character>` is efficient; the overhead of `Character` objects is acceptable for the given constraints.

## Mermaid Flowchart
```mermaid
flowchart TD
    A["Start"] --> B["Initialize deque, k"]
    B --> C["For each ch in num"]
    C --> D{"k>0 and deque not empty and deque.back > ch?"}
    D -- Yes --> E["deque.pop_back(); k--"]
    E --> D
    D -- No --> F["deque.push_back(ch)"]
    F --> G["Next ch"]
    G --> C
    C -- Done --> H["While k>0 and deque not empty"]
    H --> I{"k>0 and deque not empty?"}
    I -- Yes --> J["deque.pop_back(); k--"]
    J --> I
    I -- No --> K["Build result string from deque, skip leading zeros"]
    K --> L{"result empty?"}
    L -- Yes --> M["Return \"0\""]
    L -- No --> N["Return result"]
    M --> O["End"]
    N --> O
```
<!-- explanation:end -->
