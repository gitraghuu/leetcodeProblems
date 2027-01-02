<h2><a href="https://leetcode.com/problems/container-with-most-water/">11. Container With Most Water</a></h2><h3>Medium</h3><hr><p>You are given an integer array <code>height</code> of length <code>n</code>. There are <code>n</code> vertical lines drawn such that the two endpoints of the <code>i<sup>th</sup></code> line are <code>(i, 0)</code> and <code>(i, height[i])</code>.</p>

<p>Find two lines that together with the x-axis form a container, such that the container contains the most water.</p>

<p>Return <em>the maximum amount of water a container can store</em>.</p>

<p><strong>Notice</strong> that you may not slant the container.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<img alt="" src="https://s3-lc-upload.s3.amazonaws.com/uploads/2018/07/17/question_11.jpg" style="width: 600px; height: 287px;" />
<pre>
<strong>Input:</strong> height = [1,8,6,2,5,4,8,3,7]
<strong>Output:</strong> 49
<strong>Explanation:</strong> The above vertical lines are represented by array [1,8,6,2,5,4,8,3,7]. In this case, the max area of water (blue section) the container can contain is 49.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> height = [1,1]
<strong>Output:</strong> 1
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>n == height.length</code></li>
	<li><code>2 &lt;= n &lt;= 10<sup>5</sup></code></li>
	<li><code>0 &lt;= height[i] &lt;= 10<sup>4</sup></code></li>
</ul>

<!-- explanation:start -->
## Approach

The algorithm uses a two-pointer technique to evaluate possible containers from the widest width down to the narrowest width.

1. **Idea:**
   - Place one pointer, `left`, at the start of the array (index `0`) and another pointer, `right`, at the end of the array (index `height.length - 1` or `height.size() - 1`).
   - Track the maximum water area found so far in a variable `maxArea`, initialized to `0`.
   - At each step, calculate the area formed between `left` and `right`:
     $$\text{currArea} = \min(\text{height}[left], \text{height}[right]) \times (right - left)$$
   - Update `maxArea` with the larger of `maxArea` and `currArea`.
   - Move the pointer pointing to the shorter vertical line inward (`left++` if `height[left] < height[right]`, otherwise `right--`).
   - Continue until `left` meets `right`.

2. **Why it works and Invariant:**
   - **Limiting Factor:** The area of a container is always constrained by its shorter line. For any pair $(left, right)$, moving the taller line inward cannot increase the area because the width strictly decreases, and the height of the new container remains bounded by the shorter line (or an even shorter one).
   - **Safe Elimination:** Moving the pointer pointing to the shorter line inward eliminates all pairs between that shorter line and any line strictly between `left` and `right`. None of those eliminated pairs could produce a larger area than the current pair because their width would be smaller and their effective height cannot exceed the current shorter line.
   - **Loop Invariant:** At the start of each iteration of the loop, the global maximum area of all previously considered lines and all safely discarded pairs is recorded in `maxArea`. When `left >= right`, all possible pairs have either been evaluated or safely ruled out.

## Dry Run

Input: `height = [1, 8, 6, 2, 5, 4, 8, 3, 7]`

Initialization: `left = 0`, `right = 8`, `maxArea = 0`

| Iteration | `left` | `right` | `height[left]` | `height[right]` | `currArea` | `maxArea` | Condition: `height[left] < height[right]` | Action |
|:---:|:---:|:---:|:---:|:---:|:---:|:---:|:---:|:---:|
| 1 | 0 | 8 | 1 | 7 | $\min(1, 7) \times (8 - 0) = 8$ | $\max(0, 8) = 8$ | `1 < 7` (True) | `left++` $\to$ 1 |
| 2 | 1 | 8 | 8 | 7 | $\min(8, 7) \times (8 - 1) = 49$ | $\max(8, 49) = 49$ | `8 < 7` (False) | `right--` $\to$ 7 |
| 3 | 1 | 7 | 8 | 3 | $\min(8, 3) \times (7 - 1) = 18$ | $\max(49, 18) = 49$ | `8 < 3` (False) | `right--` $\to$ 6 |
| 4 | 1 | 6 | 8 | 8 | $\min(8, 8) \times (6 - 1) = 40$ | $\max(49, 40) = 49$ | `8 < 8` (False) | `right--` $\to$ 5 |
| 5 | 1 | 5 | 8 | 4 | $\min(8, 4) \times (5 - 1) = 16$ | $\max(49, 16) = 49$ | `8 < 4` (False) | `right--` $\to$ 4 |
| 6 | 1 | 4 | 8 | 5 | $\min(8, 5) \times (4 - 1) = 15$ | $\max(49, 15) = 49$ | `8 < 5` (False) | `right--` $\to$ 3 |
| 7 | 1 | 3 | 8 | 2 | $\min(8, 2) \times (3 - 1) = 4$ | $\max(49, 4) = 49$ | `8 < 2` (False) | `right--` $\to$ 2 |
| 8 | 1 | 2 | 8 | 6 | $\min(8, 6) \times (2 - 1) = 6$ | $\max(49, 6) = 49$ | `8 < 6` (False) | `right--` $\to$ 1 |

At iteration 9, `left = 1` and `right = 1`. The loop condition `left < right` evaluates to `false`. The function terminates and returns `maxArea = 49`.

## Time Complexity

- **$O(n)$**, where $n$ is the length of `height`.
- **Reasoning:** In every iteration of the `while (left < right)` loop, either `left` is incremented by $1$ or `right` is decremented by $1$. The distance between `left` and `right` starts at $n - 1$ and decreases by $1$ in each iteration, leading to at most $n - 1$ iterations. Inside the loop, all operations (minimum, subtraction, multiplication, maximum, and comparison) run in $O(1)$ constant time.

## Space Complexity

- **$O(1)$** auxiliary space.
- **Reasoning:** The algorithm only allocates a constant number of primitive integer variables (`left`, `right`, `maxArea`, and `currArea`). No dynamic memory or additional data structures are used.

## Algorithm Flowchart

```mermaid
flowchart TD
    A["Start"] --> B["Initialize left = 0, right = height.size - 1, maxArea = 0"]
    B --> C{"left < right?"}
    C -- "No" --> H["Return maxArea"]
    H --> I["End"]
    C -- "Yes" --> D["currArea = min(height[left], height[right]) * (right - left)"]
    D --> E["maxArea = max(maxArea, currArea)"]
    E --> F{"height[left] < height[right]?"}
    F -- "Yes" --> G1["left++"]
    F -- "No" --> G2["right--"]
    G1 --> C
    G2 --> C
```
<!-- explanation:end -->
