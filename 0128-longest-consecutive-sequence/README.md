<h2><a href="https://leetcode.com/problems/longest-consecutive-sequence/">128. Longest Consecutive Sequence</a></h2><h3>Medium</h3><hr><p>Given an unsorted array of integers <code>nums</code>, return <em>the length of the longest consecutive elements sequence.</em></p>

<p>You must write an algorithm that runs in&nbsp;<code>O(n)</code>&nbsp;time.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> nums = [100,4,200,1,3,2]
<strong>Output:</strong> 4
<strong>Explanation:</strong> The longest consecutive elements sequence is <code>[1, 2, 3, 4]</code>. Therefore its length is 4.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> nums = [0,3,7,2,5,8,4,6,0,1]
<strong>Output:</strong> 9
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> nums = [1,0,1,2]
<strong>Output:</strong> 3
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>0 &lt;= nums.length &lt;= 10<sup>5</sup></code></li>
	<li><code>-10<sup>9</sup> &lt;= nums[i] &lt;= 10<sup>9</sup></code></li>
</ul>

<!-- explanation:start -->
## Java Code

### Approach
The code stores every number from `nums` in a `HashSet<Integer>`. Duplicates are removed automatically by the set.

It then iterates over each distinct value `x` in the set. The code only processes `x` when `x - 1` is not in the set, which means `x` is the start of a consecutive sequence. For such a start, it sets `y = x + 1` and keeps incrementing `y` while `y` is present in the set. When the first missing value is reached, `y - x` is the length of that consecutive sequence. `best` stores the maximum length seen so far.

### Dry Run
Example: `nums = [100, 4, 200, 1, 3, 2]`

After insertion, `set = {1, 2, 3, 4, 100, 200}`.

For demonstration, suppose iteration visits values in the order `1, 2, 3, 4, 100, 200`. The set iteration order is not guaranteed, but the result is the same.

- `x = 1`: `0` is not in `set`, so this is a start.
  - `y = 2`, found in set, increment to `3`
  - `y = 3`, found in set, increment to `4`
  - `y = 4`, found in set, increment to `5`
  - `y = 5`, not found, stop
  - `best = max(0, 5 - 1) = 4`
- `x = 2`: `1` is in `set`, so skip
- `x = 3`: `2` is in `set`, so skip
- `x = 4`: `3` is in `set`, so skip
- `x = 100`: `99` is not in `set`, so this is a start.
  - `y = 101`, not found, stop
  - `best = max(4, 101 - 100) = 4`
- `x = 200`: `199` is not in `set`, so this is a start.
  - `y = 201`, not found, stop
  - `best = max(4, 201 - 200) = 4`

Return `4`.

### Time Complexity
Expected `O(n)`. The insertion loop does `n` average `O(1)` set operations. The outer loop visits each distinct element once. The `while` loop is entered only for sequence starts, and each element is traversed by a `while` loop at most once across all starts. Hash set operations are expected `O(1)`.

### Space Complexity
`O(n)` for the `HashSet`, which stores up to `n` distinct integers.

### Bugs or Inefficiencies
No bug under the stated constraints. `x - 1` and `x + 1` are safe because `nums[i]` is within `[-10^9, 10^9]`.

The code does perform an `x - 1` check for every distinct value, including values that are not starts of sequences. That is a constant-time check and does not change the expected `O(n)` bound. Worst-case hash collisions could degrade set operations, but that is typical of hash-based sets rather than a correctness bug.

## C++ Code

### Approach
The code creates an `unordered_set<int>` from `nums`. Duplicates are removed by the set.

It iterates over each distinct value `x` in the set. It checks whether `x - 1` is absent using `s.find(x - 1) == s.end()`. If absent, `x` starts a consecutive sequence. It sets `y = x + 1` and increments `y` while `s.find(y) != s.end()`. When a missing value is found, `y - x` is the sequence length. `best` keeps the largest length.

### Dry Run
Example: `nums = [100, 4, 200, 1, 3, 2]`

After constructing `s`, it contains `{1, 2, 3, 4, 100, 200}`.

For demonstration, suppose iteration visits values in the order `1, 2, 3, 4, 100, 200`. The `unordered_set` iteration order is not guaranteed, but the result is the same.

- `x = 1`: `s.find(0) == s.end()` is true.
  - `y = 2`, found, increment to `3`
  - `y = 3`, found, increment to `4`
  - `y = 4`, found, increment to `5`
  - `y = 5`, not found, stop
  - `best = max(0, 5 - 1) = 4`
- `x = 2`: `s.find(1) == s.end()` is false, skip
- `x = 3`: `s.find(2) == s.end()` is false, skip
- `x = 4`: `s.find(3) == s.end()` is false, skip
- `x = 100`: `s.find(99) == s.end()` is true.
  - `y = 101`, not found, stop
  - `best = max(4, 101 - 100) = 4`
- `x = 200`: `s.find(199) == s.end()` is true.
  - `y = 201`, not found, stop
  - `best = max(4, 201 - 200) = 4`

Return `4`.

### Time Complexity
Expected `O(n)`. Constructing the set takes `O(n)` average time. The outer loop visits each distinct element once. The inner `while` loop is entered only for sequence starts, and each element is traversed by an inner loop at most once across all starts. `unordered_set` operations are expected `O(1)`.

### Space Complexity
`O(n)` for the `unordered_set`, which stores up to `n` distinct integers.

### Bugs or Inefficiencies
No bug under the stated constraints. `x - 1` and `x + 1` are safe for the given range `[-10^9, 10^9]`.

The code checks `s.find(x - 1)` for every distinct element, including non-start elements. That is a constant-time operation and does not change the expected `O(n)` bound. Worst-case hash collisions could degrade operations, but that is typical of hash-based containers rather than a correctness bug.

## Flowchart

```mermaid
flowchart TD
    A["Start"] --> B["Create hash set from nums"]
    B --> C["best = 0"]
    C --> D["For each x in set"]
    D --> E{"x - 1 not in set?"}
    E -- "No" --> D
    E -- "Yes" --> F["y = x + 1"]
    F --> G{"y in set?"}
    G -- "Yes" --> H["y = y + 1"]
    H --> G
    G -- "No" --> I["best = max(best, y - x)"]
    I --> D
    D --> J["Return best"]
```
<!-- explanation:end -->
