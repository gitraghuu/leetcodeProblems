<h2><a href="https://leetcode.com/problems/search-in-rotated-sorted-array/">33. Search in Rotated Sorted Array</a></h2><h3>Medium</h3><hr><p>There is an integer array <code>nums</code> sorted in ascending order (with <strong>distinct</strong> values).</p>

<p>Prior to being passed to your function, <code>nums</code> is <strong>possibly left rotated</strong> at an unknown index <code>k</code> (<code>1 &lt;= k &lt; nums.length</code>) such that the resulting array is <code>[nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]]</code> (<strong>0-indexed</strong>). For example, <code>[0,1,2,4,5,6,7]</code> might be left rotated by&nbsp;<code>3</code>&nbsp;indices and become <code>[4,5,6,7,0,1,2]</code>.</p>

<p>Given the array <code>nums</code> <strong>after</strong> the possible rotation and an integer <code>target</code>, return <em>the index of </em><code>target</code><em> if it is in </em><code>nums</code><em>, or </em><code>-1</code><em> if it is not in </em><code>nums</code>.</p>

<p>You must write an algorithm with <code>O(log n)</code> runtime complexity.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<pre><strong>Input:</strong> nums = [4,5,6,7,0,1,2], target = 0
<strong>Output:</strong> 4
</pre><p><strong class="example">Example 2:</strong></p>
<pre><strong>Input:</strong> nums = [4,5,6,7,0,1,2], target = 3
<strong>Output:</strong> -1
</pre><p><strong class="example">Example 3:</strong></p>
<pre><strong>Input:</strong> nums = [1], target = 0
<strong>Output:</strong> -1
</pre>
<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 5000</code></li>
	<li><code>-10<sup>4</sup> &lt;= nums[i] &lt;= 10<sup>4</sup></code></li>
	<li>All values of <code>nums</code> are <strong>unique</strong>.</li>
	<li><code>nums</code> is an ascending array that is possibly rotated.</li>
	<li><code>-10<sup>4</sup> &lt;= target &lt;= 10<sup>4</sup></code></li>
</ul>

<!-- explanation:start -->
## Approach
The algorithm uses a modified binary search. In a rotated sorted array with distinct values, splitting the array at any midpoint `mid` always divides it into two halves where at least one half is normally sorted, while the other contains the rotation point.

1. **Idea:** 
   Compute the middle index `mid`. If `nums[mid]` is the target, return `mid`. Otherwise, identify which half of the current range `[l, r]` is sorted:
   - If `nums[mid] >= nums[l]`, the left half `[l, mid]` is sorted.
   - Otherwise, the right half `[mid, r]` is sorted.
   Once the sorted half is determined, check if `target` lies within its boundaries. If it does, narrow the search to that half; if not, discard that half and search the remaining half.

2. **Why it works & Loop Invariant:**
   - **Invariant:** If `target` exists in `nums`, its index must lie within the range `[l, r]`.
   - **Maintenance:** 
     - When `nums[mid] >= nums[l]`, the sub-array from index `l` to `mid` is monotonically increasing. We can definitively check if `target` falls in `[nums[l], nums[mid])`. If `nums[l] <= target < nums[mid]`, `target` must be in `[l, mid - 1]`, so we set `r = mid - 1`. If not, it can only be in `[mid + 1, r]`, so we set `l = mid + 1`.
     - When `nums[mid] < nums[l]`, the sub-array from `mid` to `r` is monotonically increasing. If `nums[mid] < target <= nums[r]`, `target` must be in `[mid + 1, r]`, so we set `l = mid + 1`. Otherwise, it must be in `[l, mid - 1]`, so we set `r = mid - 1`.
   - In every iteration, half of the search range is eliminated while preserving the invariant. If `l > r`, all possible candidate indices have been exhausted, meaning `target` is not present, and `-1` is returned.

## Dry Run

Given `nums = [4, 5, 6, 7, 0, 1, 2]` and `target = 0`:

| Iteration | `l` | `r` | `mid` | `nums[mid]` | Condition Evaluated | Action Taken |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| Initial | `0` | `6` | - | - | - | Initialize pointers |
| 1 | `0` | `6` | `3` | `7` | `nums[3] == 0` is `false`.<br>`nums[3] >= nums[0]` (`7 >= 4`) is `true`.<br>`target >= nums[0] && target < nums[3]` (`0 >= 4 && 0 < 7`) is `false`. | `l = mid + 1` &rarr; `l = 4` |
| 2 | `4` | `6` | `5` | `1` | `nums[5] == 0` is `false`.<br>`nums[5] >= nums[4]` (`1 >= 0`) is `true`.<br>`target >= nums[4] && target < nums[5]` (`0 >= 0 && 0 < 1`) is `true`. | `r = mid - 1` &rarr; `r = 4` |
| 3 | `4` | `4` | `4` | `0` | `nums[4] == 0` is `true`. | Return `mid` (`4`) |

## Time Complexity
- **Worst-case / Average-case:** $O(\log n)$, where $n$ is the length of `nums`. In each iteration of the `while` loop, the algorithm performs constant-time comparisons and discards at least half of the remaining elements (`r - l + 1`), halving the search space until the target is found or the search space becomes empty.
- **Best-case:** $O(1)$, when the element at the initial `mid` is the target.

## Space Complexity
- **Total Space:** $O(1)$ auxiliary space. The algorithm only uses three integer variables (`l`, `r`, and `mid`) to track array indices, requiring no dynamic allocation or recursive stack frames.

## Algorithm Flowchart

```mermaid
flowchart TD
    A["Start search(nums, target)"] --> B{"nums is empty?"}
    B -- "Yes" --> C["Return -1"]
    B -- "No" --> D["l = 0, r = nums.length - 1"]
    D --> E{"l <= r?"}
    E -- "No" --> F["Return -1"]
    E -- "Yes" --> G["mid = (l + r) / 2"]
    G --> H{"nums[mid] == target?"}
    H -- "Yes" --> I["Return mid"]
    H -- "No" --> J{"nums[mid] >= nums[l]?"}
    J -- "Yes" --> K{"target >= nums[l] and target < nums[mid]?"}
    K -- "Yes" --> L["r = mid - 1"]
    K -- "No" --> M["l = mid + 1"]
    J -- "No" --> N{"target > nums[mid] and target <= nums[r]?"}
    N -- "Yes" --> O["l = mid + 1"]
    N -- "No" --> P["r = mid - 1"]
    L --> E
    M --> E
    O --> E
    P --> E
```
<!-- explanation:end -->
