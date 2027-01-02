<h2><a href="https://leetcode.com/problems/merge-intervals/">56. Merge Intervals</a></h2><h3>Medium</h3><hr><p>Given an array&nbsp;of <code>intervals</code>&nbsp;where <code>intervals[i] = [start<sub>i</sub>, end<sub>i</sub>]</code>, merge all overlapping intervals, and return <em>an array of the non-overlapping intervals that cover all the intervals in the input</em>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> intervals = [[1,3],[2,6],[8,10],[15,18]]
<strong>Output:</strong> [[1,6],[8,10],[15,18]]
<strong>Explanation:</strong> Since intervals [1,3] and [2,6] overlap, merge them into [1,6].
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> intervals = [[1,4],[4,5]]
<strong>Output:</strong> [[1,5]]
<strong>Explanation:</strong> Intervals [1,4] and [4,5] are considered overlapping.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> intervals = [[4,7],[1,4]]
<strong>Output:</strong> [[1,7]]
<strong>Explanation:</strong> Intervals [1,4] and [4,7] are considered overlapping.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= intervals.length &lt;= 10<sup>4</sup></code></li>
	<li><code>intervals[i].length == 2</code></li>
	<li><code>0 &lt;= start<sub>i</sub> &lt;= end<sub>i</sub> &lt;= 10<sup>4</sup></code></li>
</ul>

<!-- explanation:start -->
## Approach
The algorithm merges overlapping intervals by first sorting them and then performing a single sequential pass.

1. **Sorting**: The intervals are sorted in ascending order by their start values.
2. **Sequential Merge**: 
   - A variable `prev` is initialized with the first interval `intervals[0]`.
   - The algorithm iterates through the remaining intervals from index `1` to `intervals.size() - 1`.
   - For each interval `intervals[i]`:
     - If its start value is less than or equal to `prev[1]` (`intervals[i][0] <= prev[1]`), the current interval overlaps with `prev`. They are merged by updating `prev[1]` to the maximum of `prev[1]` and `intervals[i][1]`.
     - If it does not overlap, `prev` is complete. `prev` is appended to the result list `ans`, and `prev` is re-assigned to `intervals[i]`.
   - After the loop finishes, the final `prev` is added to `ans`.

**Why it works and Invariant**:
Sorting by start time ensures that for any interval at index `i`, its start time is greater than or equal to the start time of all preceding intervals ($0$ to $i-1$). Therefore, an incoming interval can only overlap with the immediately preceding active interval `prev`. It cannot overlap with any interval already appended to `ans`. 

*Loop Invariant*: At the start of each iteration `i`, `prev` contains the merged result of all intervals encountered from the start of the current contiguous cluster up to index `i - 1`, and `ans` contains all fully merged, non-overlapping intervals prior to `prev`.

## Dry Run
Input: `intervals = [[1, 3], [2, 6], [8, 10], [15, 18]]`

After sorting: `intervals = [[1, 3], [2, 6], [8, 10], [15, 18]]`
Initial setup: `ans = []`, `prev = [1, 3]`

| Step | `i` | `intervals[i]` | Condition: `intervals[i][0] <= prev[1]` | Action | `prev` | `ans` |
|---|---|---|---|---|---|---|
| Initialization | - | - | - | Set `prev = intervals[0]` | `[1, 3]` | `[]` |
| Loop 1 | `1` | `[2, 6]` | `2 <= 3` (True) | `prev[1] = max(3, 6)` | `[1, 6]` | `[]` |
| Loop 2 | `2` | `[8, 10]` | `8 <= 6` (False) | Append `prev` to `ans`, `prev = [8, 10]` | `[8, 10]` | `[[1, 6]]` |
| Loop 3 | `3` | `[15, 18]` | `15 <= 10` (False) | Append `prev` to `ans`, `prev = [15, 18]` | `[15, 18]` | `[[1, 6], [8, 10]]` |
| After Loop | - | - | - | Append `prev` to `ans` | `[15, 18]` | `[[1, 6], [8, 10], [15, 18]]` |

## Time Complexity
- **Sorting**: Sorting an array of $N$ intervals takes $O(N \log N)$ comparisons.
- **Linear Scan**: Iterating through the array from index `1` to $N - 1$ performs constant time $O(1)$ operations per element, taking $O(N)$ time.
- **Total Time Complexity**: $O(N \log N)$, dominated by the sorting step.

## Space Complexity
- **Result Storage**: The list `ans` stores up to $N$ non-overlapping intervals, taking $O(N)$ space.
- **Variable `prev`**: Stores a single interval of two integers, taking $O(1)$ space.
- **Sorting Space**: The sorting operation utilizes internal memory for recursion stack or buffer, which is $O(\log N)$ in C++ (`std::sort`) and $O(N)$ in Java (`Arrays.sort` with objects).
- **Total Space Complexity**: $O(N)$ to hold the output and manage sorting overhead.

## Algorithm Flowchart
```mermaid
flowchart TD
    A["Start"] --> B{"Is intervals empty?"}
    B -- "Yes" --> C["Return empty ans"]
    B -- "No" --> D["Sort intervals by start time"]
    D --> E["Initialize ans as empty list"]
    E --> F["Set prev = intervals[0]"]
    F --> G["Set i = 1"]
    G --> H{"i < intervals.size()?"}
    H -- "Yes" --> I{"intervals[i][0] <= prev[1]?"}
    I -- "Yes" --> J["prev[1] = max(prev[1], intervals[i][1])"]
    I -- "No" --> K["Add prev to ans"]
    K --> L["prev = intervals[i]"]
    J --> M["Increment i by 1"]
    L --> M
    M --> H
    H -- "No" --> N["Add prev to ans"]
    N --> O["Return ans"]
```
<!-- explanation:end -->
