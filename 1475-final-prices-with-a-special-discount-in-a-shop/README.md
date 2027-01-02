<h2><a href="https://leetcode.com/problems/final-prices-with-a-special-discount-in-a-shop/">1475. Final Prices With a Special Discount in a Shop</a></h2><h3>Easy</h3><hr><p>You are given an integer array <code>prices</code> where <code>prices[i]</code> is the price of the <code>i<sup>th</sup></code> item in a shop.</p>

<p>There is a special discount for items in the shop. If you buy the <code>i<sup>th</sup></code> item, then you will receive a discount equivalent to <code>prices[j]</code> where <code>j</code> is the minimum index such that <code>j &gt; i</code> and <code>prices[j] &lt;= prices[i]</code>. Otherwise, you will not receive any discount at all.</p>

<p>Return an integer array <code>answer</code> where <code>answer[i]</code> is the final price you will pay for the <code>i<sup>th</sup></code> item of the shop, considering the special discount.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> prices = [8,4,6,2,3]
<strong>Output:</strong> [4,2,4,2,3]
<strong>Explanation:</strong> 
For item 0 with price[0]=8 you will receive a discount equivalent to prices[1]=4, therefore, the final price you will pay is 8 - 4 = 4.
For item 1 with price[1]=4 you will receive a discount equivalent to prices[3]=2, therefore, the final price you will pay is 4 - 2 = 2.
For item 2 with price[2]=6 you will receive a discount equivalent to prices[3]=2, therefore, the final price you will pay is 6 - 2 = 4.
For items 3 and 4 you will not receive any discount at all.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> prices = [1,2,3,4,5]
<strong>Output:</strong> [1,2,3,4,5]
<strong>Explanation:</strong> In this case, for all items, you will not receive any discount at all.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> prices = [10,1,1,6]
<strong>Output:</strong> [9,0,1,6]
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= prices.length &lt;= 500</code></li>
	<li><code>1 &lt;= prices[i] &lt;= 1000</code></li>
</ul>

<!-- explanation:start -->
## Approach
The algorithm uses a **Monotonic Stack** (specifically, a monotonically increasing stack with respect to values, storing indices) to find the "next smaller or equal element" to the right for each item.

1.  **Iterate** through the `prices` array from left to right (index `i`).
2.  **Maintain a stack** storing indices of items that have not yet found their discount.
3.  For the current price `prices[i]`:
    *   While the stack is not empty **AND** the price at the index on top of the stack (`prices[stack.top()]`) is **greater than or equal to** the current price `prices[i]`:
        *   The current item `i` is the first valid discount for the item at the top of the stack.
        *   Apply discount: `prices[stack.top()] -= prices[i]`.
        *   Pop that index from the stack (its final price is determined).
    *   Push the current index `i` onto the stack (it waits for its own discount).
4.  Items remaining in the stack at the end have no valid discount to their right; their prices remain unchanged (original value).
5.  Return the modified `prices` array.

**Key Invariant**: The stack stores indices of a strictly increasing sequence of prices (from bottom to top). When a new price `prices[i]` arrives, it resolves (pops) all previous larger-or-equal prices because `i` is the *minimum* index `j > top` satisfying `prices[j] <= prices[top]`.

---

## Dry Run

**Input:** `prices = [8, 4, 6, 2, 3]`

| Step | `i` | `prices[i]` | Stack (Indices) | Stack (Values) | Action | `prices` State |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | 0 | 8 | `[]` | `[]` | Push 0 | `[8, 4, 6, 2, 3]` |
| 2 | 1 | 4 | `[0]` | `[8]` | `8 >= 4` True. Pop 0. `prices[0] = 8-4=4`. Push 1. | `[4, 4, 6, 2, 3]` |
| 3 | 2 | 6 | `[1]` | `[4]` | `4 >= 6` False. Push 2. | `[4, 4, 6, 2, 3]` |
| 4 | 3 | 2 | `[1, 2]` | `[4, 6]` | `6 >= 2` True. Pop 2. `prices[2] = 6-2=4`.<br>`4 >= 2` True. Pop 1. `prices[1] = 4-2=2`.<br>Push 3. | `[4, 2, 4, 2, 3]` |
| 5 | 4 | 3 | `[3]` | `[2]` | `2 >= 3` False. Push 4. | `[4, 2, 4, 2, 3]` |
| End | - | - | `[3, 4]` | `[2, 3]` | No more items. Remaining indices (3, 4) keep current prices. | **`[4, 2, 4, 2, 3]`** |

**Output:** `[4, 2, 4, 2, 3]` (Matches Expected)

---

## Complexity Analysis

### Time Complexity: **O(N)**
*   `N` is `prices.length`.
*   Each index is pushed onto the stack exactly **once**.
*   Each index is popped from the stack at most **once**.
*   The `while` loop across all iterations executes at most `N` pops total.
*   Total operations $\approx 2N \in O(N)$.

### Space Complexity: **O(N)**
*   In the worst case (strictly increasing prices, e.g., `[1, 2, 3, 4, 5]`), nothing is popped.
*   The stack stores up to `N` indices.
*   The output modifies the input array in-place (allowed by signature), so no extra output array allocation.

---

## Bugs & Inefficiencies

### 1. Input Mutation (Side Effect)
**Code:** `prices[top] -= prices[i]`
**Observation:** The function modifies the input `prices` array in-place and returns it.
**Correctness:** The problem statement says "Return an integer array `answer`...". It does not explicitly forbid mutating the input. On LeetCode, this is accepted standard practice for this specific problem signature . **Not a functional bug**, but a side effect the caller might not expect.

### 2. Logic Correctness: `>=` Condition
**Code:** `prices[top] >= prices[i]`
**Spec:** "discount equivalent to `prices[j]` where `j` is the minimum index such that `j > i` and `prices[j] <= prices[i]`".
**Match:** The condition `prices[top] >= prices[i]` (equivalent to `prices[i] <= prices[top]`) correctly identifies the first `j` (current `i`) to the right where price is `<=`. Because we iterate left-to-right, the first time this condition is met for a specific stack element is the minimum `j`. **Logic is correct.**

## Algorithm Flowchart
```mermaid
flowchart TD
A["Stack empty, i = 0"] --> B{"i < n?"}
B -- No --> Z["Return prices"]
B -- Yes --> C{"Stack not empty and price at top >= price at i?"}
C -- Yes --> D["Subtract price at i from price at top, then pop"]
D --> C
C -- No --> E["Push i, then i = i + 1"]
E --> B
```
<!-- explanation:end -->
