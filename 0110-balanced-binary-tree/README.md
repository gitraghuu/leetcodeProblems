<h2><a href="https://leetcode.com/problems/balanced-binary-tree/">110. Balanced Binary Tree</a></h2><h3>Easy</h3><hr><p>Given a binary tree, determine if it is <span data-keyword="height-balanced"><strong>height-balanced</strong></span>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2020/10/06/balance_1.jpg" style="width: 342px; height: 221px;" />
<pre>
<strong>Input:</strong> root = [3,9,20,null,null,15,7]
<strong>Output:</strong> true
</pre>

<p><strong class="example">Example 2:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2020/10/06/balance_2.jpg" style="width: 452px; height: 301px;" />
<pre>
<strong>Input:</strong> root = [1,2,2,3,3,null,null,4,4]
<strong>Output:</strong> false
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> root = []
<strong>Output:</strong> true
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li>The number of nodes in the tree is in the range <code>[0, 5000]</code>.</li>
	<li><code>-10<sup>4</sup> &lt;= Node.val &lt;= 10<sup>4</sup></code></li>
</ul>

<!-- explanation:start -->
## Approach

The approach uses a bottom-up post-order traversal to compute the height of every subtree while checking the balance condition.

1. **Height Calculation with Sentinel Propagation**: 
   The function `height(root)` computes the depth of a given subtree:
   - An empty node (`null` / `nullptr`) has a height of `0`.
   - The function recursively calls `height` on the left child, then on the right child.
   - If either child subtree returns `-1`, the subtree is already unbalanced, so `-1` is immediately returned upward.
   - If the absolute difference between `leftHeight` and `rightHeight` exceeds `1`, the current node is unbalanced, so it returns `-1`.
   - Otherwise, the subtree is balanced, and its height is `max(leftHeight, rightHeight) + 1`.

2. **Overall Balance Check**:
   The function `isBalanced(root)` checks if `root` is `null` (returning `true`). If not null, it evaluates `height(root)`. If the return value is `-1`, the tree is unbalanced (`false`); otherwise, it is balanced (`true`).

**Invariant**:
For any node $u$, `height(u)` returns the true height of the subtree rooted at $u$ if and only if that subtree is height-balanced; otherwise, it returns `-1`.

---

## Dry Run

Consider the tree: `root = [3, 9, 20, null, null, 15, 7]`

```
       3
      / \
     9   20
        /  \
       15   7
```

| Step | Function Call | Current Node | `leftHeight` | `rightHeight` | Condition Evaluated | Return Value |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | `isBalanced(3)` | 3 | — | — | `root == null` is `false` | Calls `height(3)` |
| 2 | `height(3)` | 3 | Pending | Pending | Recursive call to left child | Calls `height(9)` |
| 3 | `height(9)` | 9 | Pending | Pending | Recursive call to left child | Calls `height(null)` |
| 4 | `height(null)` | `null` | — | — | `root == null` is `true` | Returns `0` |
| 5 | `height(9)` | 9 | `0` | Pending | Recursive call to right child | Calls `height(null)` |
| 6 | `height(null)` | `null` | — | — | `root == null` is `true` | Returns `0` |
| 7 | `height(9)` | 9 | `0` | `0` | `abs(0 - 0) <= 1` | Returns `max(0, 0) + 1 = 1` |
| 8 | `height(3)` | 3 | `1` | Pending | Recursive call to right child | Calls `height(20)` |
| 9 | `height(20)` | 20 | Pending | Pending | Recursive call to left child | Calls `height(15)` |
| 10 | `height(15)` | 15 | `0` | `0` | Children are `null` (return 0); `abs(0 - 0) <= 1` | Returns `max(0, 0) + 1 = 1` |
| 11 | `height(20)` | 20 | `1` | Pending | Recursive call to right child | Calls `height(7)` |
| 12 | `height(7)` | 7 | `0` | `0` | Children are `null` (return 0); `abs(0 - 0) <= 1` | Returns `max(0, 0) + 1 = 1` |
| 13 | `height(20)` | 20 | `1` | `1` | `abs(1 - 1) <= 1` | Returns `max(1, 1) + 1 = 2` |
| 14 | `height(3)` | 3 | `1` | `2` | `abs(1 - 2) <= 1` | Returns `max(1, 2) + 1 = 3` |
| 15 | `isBalanced(3)` | 3 | — | — | `height(3) == -1` is `false` | Returns `true` |

---

## Time Complexity

- **Total Time Complexity**: $O(N)$, where $N$ is the number of nodes in the tree.
  - The traversal visits each node in the binary tree at most once.
  - At each node, computing the absolute difference and maximum between `leftHeight` and `rightHeight` takes $O(1)$ constant time operations.

---

## Space Complexity

- **Total Space Complexity**: $O(H)$, where $H$ is the height of the tree.
  - Space is consumed solely by the recursive call stack.
  - **Worst Case**: $O(N)$ when the tree is degenerate (skewed like a linked list), causing the recursion stack to grow to depth $N$.
  - **Best Case**: $O(\log N)$ when the tree is completely balanced, limiting the call stack depth to $\log_2 N$.

---

## Algorithm Flowchart

```mermaid
flowchart TD
    A["Start isBalanced(root)"] --> B{"root == null?"}
    B -- "Yes" --> C["Return true"]
    B -- "No" --> D["Call height(root)"]
    
    D --> E{"node == null?"}
    E -- "Yes" --> F["Return 0"]
    E -- "No" --> G["leftHeight = height(node.left)"]
    G --> H["rightHeight = height(node.right)"]
    H --> I{"leftHeight == -1 or rightHeight == -1?"}
    I -- "Yes" --> J["Return -1"]
    I -- "No" --> K{"abs(leftHeight - rightHeight) > 1?"}
    K -- "Yes" --> J
    K -- "No" --> L["Return max(leftHeight, rightHeight) + 1"]
    
    L --> M{"height(root) == -1?"}
    J --> M
    M -- "Yes" --> N["Return false"]
    M -- "No" --> O["Return true"]
```
<!-- explanation:end -->
