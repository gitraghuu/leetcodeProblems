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
## ApproachThe algorithm uses a **Monotonic Stack** (specifically, a monotonically increasing stack with respect to values, storing indices) to find the "next smaller or equal element" to the right for each item.

1.  **Iterate** through the `prices` array from left to right (index `i`).
2.  **Maintain a stack** (`arr` in C++, `st` in Java) storing indices of items that have not yet found their discount.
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
*   In the worst case (strictly decreasing prices, e.g., `[5, 4, 3, 2, 1]`), no pops occur until the end (or never if strictly increasing).
*   The stack stores up to `N` indices.
*   The output modifies the input array in-place (allowed by signature), so no extra output array allocation.

---

## Bugs & Inefficiencies

### 1. Input Mutation (Side Effect)
**Code:** `prices[arr.back()] -= prices[i];` (C++) / `prices[st.pop()] -= prices[i];` (Java)
**Observation:** The function modifies the input `prices` array in-place and returns it.
**Correctness:** The problem statement says "Return an integer array `answer`...". It does not explicitly forbid mutating the input. On LeetCode, this is accepted standard practice for this specific problem signature (`vector<int>&` / `int[]`). **Not a functional bug**, but a side effect the caller might not expect.

### 2. C++: Signed/Unsigned Comparison Warning
**Code:** `for(int i = 0; i < prices.size(); i++)`
**Issue:** `prices.size()` returns `size_t` (unsigned). `i` is `int` (signed).
**Risk:** On very large inputs (near `INT_MAX`), comparison logic can behave unexpectedly due to implicit conversion of `i` to unsigned. Constraints say `length <= 500`, so **no practical bug here**, but static analyzers flag it.
**Fix:** Use `size_t i` or `int n = prices.size(); i < n`.

### 3. C++: `vector<int>` used as Stack
**Code:** `vector<int> arr; ... arr.back() ... arr.pop_back() ... arr.push_back(i)`
**Observation:** `std::vector` works perfectly as a stack (LIFO) with `back()`, `pop_back()`, `push_back()`. It avoids the overhead of `std::stack` adapter and allows iteration/inspection if needed. **This is efficient and idiomatic C++.**

### 4. Java: `Stack<Integer>` vs `ArrayDeque`
**Code:** `Stack<Integer> st = new Stack<>();`
**Observation:** `java.util.Stack` is a legacy class, synchronized (thread-safe), which adds slight overhead. `ArrayDeque` is preferred for non-threaded stack usage in modern Java.
**Impact:** Negligible for `N <= 500`. **Not a functional bug.**

### 5. Logic Correctness: `>=` Condition
**Code:** `prices[arr.back()] >= prices[i]`
**Spec:** "discount equivalent to `prices[j]` where `j` is the minimum index such that `j > i` and `prices[j] <= prices[i]`".
**Match:** The condition `prices[top] >= prices[i]` (equivalent to `prices[i] <= prices[top]`) correctly identifies the first `j` (current `i`) to the right where price is `<=`. Because we iterate left-to-right, the first time this condition is met for a specific stack element is the minimum `j`. **Logic is correct.**

---

## Mermaid Flowchart

```mermaid
flowchart TD
    Start("Start: finalPrices(prices)")
    InitStack("Initialize Empty Stack 'st'")
    LoopStart("For i = 0 to prices.length - 1")
    CheckStackEmpty("{Is Stack Empty?}")
    CheckCondition("{prices[st.peek()] >= prices[i]?}")
    ApplyDiscount("prices[st.pop()] -= prices[i]")
    PushCurrent("st.push(i)")
    NextIter("Increment i")
    CheckEnd("{i < prices.length?}")
    ReturnResult("Return prices")
    End("End")

    Start --> InitStack
    InitStack --> LoopStart
    LoopStart --> CheckEnd
    CheckEnd -- Yes --> CheckStackEmpty
    CheckEnd -- No --> ReturnResult
    CheckStackEmpty -- Yes --> PushCurrent
    CheckStackEmpty -- No --> CheckCondition
    CheckCondition -- True --> ApplyDiscount
    ApplyDiscount --> CheckStackEmpty
    CheckCondition -- False --> PushCurrent
    PushCurrent --> NextIter
    NextIter --> LoopStart
    ReturnResult --> End
```
<!-- explanation:end -->
