<h2><a href="https://leetcode.com/problems/permutations/">46. Permutations</a></h2><h3>Medium</h3><hr><p>Given an array <code>nums</code> of distinct integers, return all the possible <span data-keyword="permutation-array">permutations</span>. You can return the answer in <strong>any order</strong>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<pre><strong>Input:</strong> nums = [1,2,3]
<strong>Output:</strong> [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
</pre><p><strong class="example">Example 2:</strong></p>
<pre><strong>Input:</strong> nums = [0,1]
<strong>Output:</strong> [[0,1],[1,0]]
</pre><p><strong class="example">Example 3:</strong></p>
<pre><strong>Input:</strong> nums = [1]
<strong>Output:</strong> [[1]]
</pre>
<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 6</code></li>
	<li><code>-10 &lt;= nums[i] &lt;= 10</code></li>
	<li>All the integers of <code>nums</code> are <strong>unique</strong>.</li>
</ul>

<!-- explanation:start -->
## Approach
The algorithm generates all permutations of the array using backtracking with in-place element swapping.

**The Idea**
To construct every permutation, every element must have a turn at occupying each position in the array. Starting at index `i = 0`, the algorithm fixes an element at index `i` by swapping the current element `arr[i]` with an element at index `j` (where `j` ranges from `i` to the end of the array). It then recursively moves to the next position `i + 1`. Once all downstream permutations with that fixed element are generated, it swaps `arr[i]` and `arr[j]` back to restore the array to its previous state (backtracking) so the next candidate can be placed at index `i`.

*(Note: The Java code uses the expression `arr[i] = arr[i] + arr[j] - (arr[j] = arr[i]);` which evaluates `arr[j] = arr[i]` first, then calculates the swap without a temporary variable, performing the exact same operation as C++'s `swap(nums[i], nums[j])`.)*

**Why It Works and The Invariant**
At any recursive call with index `i`:
- **Invariant:** The subarray from index `0` to `i - 1` contains a fixed prefix of chosen elements, and the subarray from `i` to `n - 1` contains the remaining unused elements available for selection.
- By iterating `j` from `i` to `n - 1` and swapping `arr[i]` with `arr[j]`, every unused element is tested in the `i`-th position exactly once.
- When `i` reaches `n`, all `n` positions have been filled. The current sequence in `arr` is a complete, unique permutation, which is copied and added to the result list. Backtracking ensures that each level of recursion restores the exact configuration it started with, keeping the invariant valid for the next iteration of loop `j`.

## Dry Run
Let `nums = [1, 2, 3]`.

| Step | Call / Action | `i` | `j` | `arr` / `nums` | `res` / `lst` |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | `permute([1, 2, 3])` | - | - | `[1, 2, 3]` | `[]` |
| 2 | Call `perms(0)` | `0` | - | `[1, 2, 3]` | `[]` |
| 3 | Loop `j = 0`: Swap `arr[0], arr[0]` | `0` | `0` | `[1, 2, 3]` | `[]` |
| 4 | Call `perms(1)` | `1` | - | `[1, 2, 3]` | `[]` |
| 5 | Loop `j = 1`: Swap `arr[1], arr[1]` | `1` | `1` | `[1, 2, 3]` | `[]` |
| 6 | Call `perms(2)` | `2` | - | `[1, 2, 3]` | `[]` |
| 7 | Loop `j = 2`: Swap `arr[2], arr[2]` | `2` | `2` | `[1, 2, 3]` | `[]` |
| 8 | Call `perms(3)` | `3` | - | `[1, 2, 3]` | `[]` |
| 9 | Base case: `i == 3`, add copy of `arr` | `3` | - | `[1, 2, 3]` | `[[1, 2, 3]]` |
| 10 | Return to `i = 2`: Swap `arr[2], arr[2]` | `2` | `2` | `[1, 2, 3]` | `[[1, 2, 3]]` |
| 11 | Loop `j` ends for `i = 2`, return to `i = 1` | `1` | `1` | `[1, 2, 3]` | `[[1, 2, 3]]` |
| 12 | Restore: Swap `arr[1], arr[1]` | `1` | `1` | `[1, 2, 3]` | `[[1, 2, 3]]` |
| 13 | Loop `j = 2`: Swap `arr[1], arr[2]` | `1` | `2` | `[1, 3, 2]` | `[[1, 2, 3]]` |
| 14 | Call `perms(2)` | `2` | - | `[1, 3, 2]` | `[[1, 2, 3]]` |
| 15 | Loop `j = 2`: Swap `arr[2], arr[2]` | `2` | `2` | `[1, 3, 2]` | `[[1, 2, 3]]` |
| 16 | Call `perms(3)` | `3` | - | `[1, 3, 2]` | `[[1, 2, 3]]` |
| 17 | Base case: `i == 3`, add copy of `arr` | `3` | - | `[1, 3, 2]` | `[[1, 2, 3], [1, 3, 2]]` |
| 18 | Return to `i = 2`: Swap `arr[2], arr[2]` | `2` | `2` | `[1, 3, 2]` | `[[1, 2, 3], [1, 3, 2]]` |
| 19 | Loop `j` ends for `i = 2`, return to `i = 1` | `1` | `2` | `[1, 3, 2]` | `[[1, 2, 3], [1, 3, 2]]` |
| 20 | Restore: Swap `arr[1], arr[2]` | `1` | `2` | `[1, 2, 3]` | `[[1, 2, 3], [1, 3, 2]]` |
| 21 | Loop `j` ends for `i = 1`, return to `i = 0` | `0` | `0` | `[1, 2, 3]` | `[[1, 2, 3], [1, 3, 2]]` |
| 22 | Restore: Swap `arr[0], arr[0]` | `0` | `0` | `[1, 2, 3]` | `[[1, 2, 3], [1, 3, 2]]` |
| 23 | Loop `j = 1`: Swap `arr[0], arr[1]` | `0` | `1` | `[2, 1, 3]` | `[[1, 2, 3], [1, 3, 2]]` |
| 24 | Call `perms(1)` (branches similarly) | `1` | - | `[2, 1, 3]` | `... adds [2, 1, 3], [2, 3, 1]` |
| 25 | Restore: Swap `arr[0], arr[1]` | `0` | `1` | `[1, 2, 3]` | `...` |
| 26 | Loop `j = 2`: Swap `arr[0], arr[2]` | `0` | `2` | `[3, 2, 1]` | `... adds [3, 2, 1], [3, 1, 2]` |
| 27 | Restore: Swap `arr[0], arr[2]` | `0` | `2` | `[1, 2, 3]` | Complete list of 6 permutations |

## Time Complexity
- **Base Case Work:** There are $n!$ total permutations. When $i = n$, the algorithm copies the entire array of length $n$ into a new list. This takes $O(n)$ time per permutation, contributing $O(n \cdot n!)$ in total.
- **Internal Recursive Calls:** The number of recursive calls made across all levels is:
  $$\sum_{k=0}^{n} \frac{n!}{k!} \leq e \cdot n! = O(n!)$$
  Inside each call, swapping elements and advancing indices takes $O(1)$ time per loop iteration.
- **Total Time Complexity:** $O(n \cdot n!)$.

## Space Complexity
- **Recursion Stack:** The maximum depth of the recursive call stack is $n$, corresponding to indices $i = 0$ through $i = n$. This requires $O(n)$ auxiliary space.
- **Result Storage:** The output list stores $n!$ permutations, each of size $n$, requiring $O(n \cdot n!)$ space to store the results.
- **Total Space Complexity:** $O(n)$ auxiliary space excluding the output list, or $O(n \cdot n!)$ total space including the output storage.

## Algorithm Flowchart
```mermaid
flowchart TD
    Start["Start permute(nums)"] --> Init["Initialize res / lst = []"]
    Init --> CheckEmpty{"Is nums empty?"}
    CheckEmpty -- "Yes" --> ReturnRes["Return res / lst"]
    CheckEmpty -- "No" --> CallPerms["Call perms(0, res, nums)"]
    
    CallPerms --> CheckBase{"i == nums.length?"}
    CheckBase -- "Yes" --> CopyAdd["Create copy of nums and add to res / lst"]
    CopyAdd --> ReturnCall["Return to caller"]
    
    CheckBase -- "No" --> InitLoop["Initialize j = i"]
    InitLoop --> CheckLoop{"j < nums.length?"}
    
    CheckLoop -- "Yes" --> SwapForward["Swap nums[i] with nums[j]"]
    SwapForward --> Recurse["Call perms(i + 1, res, nums)"]
    Recurse --> SwapBack["Swap nums[i] with nums[j] (backtrack)"]
    SwapBack --> IncJ["Increment j by 1"]
    IncJ --> CheckLoop
    
    CheckLoop -- "No" --> ReturnCall
    ReturnCall --> DoneRecursion{"All recursive calls finished?"}
    DoneRecursion -- "No" --> Recurse
    DoneRecursion -- "Yes" --> ReturnRes
```
<!-- explanation:end -->
