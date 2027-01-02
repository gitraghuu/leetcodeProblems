<h2><a href="https://leetcode.com/problems/maximum-depth-of-binary-tree/">104. Maximum Depth of Binary Tree</a></h2><h3>Easy</h3><hr><p>Given the <code>root</code> of a binary tree, return <em>its maximum depth</em>.</p>

<p>A binary tree&#39;s <strong>maximum depth</strong>&nbsp;is the number of nodes along the longest path from the root node down to the farthest leaf node.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2020/11/26/tmp-tree.jpg" style="width: 400px; height: 277px;" />
<pre>
<strong>Input:</strong> root = [3,9,20,null,null,15,7]
<strong>Output:</strong> 3
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> root = [1,null,2]
<strong>Output:</strong> 2
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li>The number of nodes in the tree is in the range <code>[0, 10<sup>4</sup>]</code>.</li>
	<li><code>-100 &lt;= Node.val &lt;= 100</code></li>
</ul>

<!-- explanation:start -->
## Approach

The approach uses recursive post-order depth-first search to find the maximum depth of the binary tree.

1. **Base Case**: If the current node (`root`) is `null` (or `nullptr`), the tree has no nodes, so its depth is `0`.
2. **Recursive Step**: For any non-null node, the maximum depth extending through that node is `1` (accounting for the node itself) plus the maximum of:
   - The maximum depth of its left subtree, obtained by calling `maxDepth(root.left)`.
   - The maximum depth of its right subtree, obtained by calling `maxDepth(root.right)`.
3. **Why it works**: A tree's maximum depth is recursively defined by the maximum depth of its subtrees. The invariant maintained at every step is: for any subtree rooted at `node`, `maxDepth(node)` returns the exact count of nodes on the longest path from `node` down to its deepest leaf. Once both subtrees return their respective depths, taking the larger of the two and adding `1` guarantees the correct depth for the current subtree.

## Dry Run

Consider the tree: `root = [3, 9, 20, null, null, 15, 7]`

```text
       3
      / \
     9   20
        /  \
       15   7
```

| Step | Function Call | `root == null`? | Left Subtree Depth | Right Subtree Depth | Return Value (`1 + max(...)`) |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | `maxDepth(3)` | False | Evaluates `maxDepth(9)` | Pending | Pending |
| 2 | `maxDepth(9)` | False | Evaluates `maxDepth(null)` | Pending | Pending |
| 3 | `maxDepth(null)` | True | — | — | `0` |
| 4 | `maxDepth(9)` | False | `0` | Evaluates `maxDepth(null)` | Pending |
| 5 | `maxDepth(null)` | True | — | — | `0` |
| 6 | `maxDepth(9)` | False | `0` | `0` | `1 + max(0, 0) = 1` |
| 7 | `maxDepth(3)` | False | `1` | Evaluates `maxDepth(20)` | Pending |
| 8 | `maxDepth(20)` | False | Evaluates `maxDepth(15)` | Pending | Pending |
| 9 | `maxDepth(15)` | False | Evaluates `maxDepth(null)` | Pending | Pending |
| 10 | `maxDepth(null)` | True | — | — | `0` |
| 11 | `maxDepth(15)` | False | `0` | Evaluates `maxDepth(null)` | Pending |
| 12 | `maxDepth(null)` | True | — | — | `0` |
| 13 | `maxDepth(15)` | False | `0` | `0` | `1 + max(0, 0) = 1` |
| 14 | `maxDepth(20)` | False | `1` | Evaluates `maxDepth(7)` | Pending |
| 15 | `maxDepth(7)` | False | Evaluates `maxDepth(null)` | Pending | Pending |
| 16 | `maxDepth(null)` | True | — | — | `0` |
| 17 | `maxDepth(7)` | False | `0` | Evaluates `maxDepth(null)` | Pending |
| 18 | `maxDepth(null)` | True | — | — | `0` |
| 19 | `maxDepth(7)` | False | `0` | `0` | `1 + max(0, 0) = 1` |
| 20 | `maxDepth(20)` | False | `1` | `1` | `1 + max(1, 1) = 2` |
| 21 | `maxDepth(3)` | False | `1` | `2` | `1 + max(1, 2) = 3` |

Final return value: `3`.

## Time Complexity

- **$O(N)$**, where $N$ is the number of nodes in the binary tree.
- **Reasoning**: The recursion visits every node in the tree exactly once. At each node, constant-time operations are performed: a null pointer check, function call invocations, finding the maximum of two values, and an addition.

## Space Complexity

- **$O(H)$**, where $H$ is the height of the binary tree.
- **Reasoning**: Space is consumed by the implicit call stack during recursion.
  - In the worst case (a degenerate or skewed tree resembling a linked list), $H = N$, requiring $O(N)$ stack frames.
  - In the best case (a completely balanced binary tree), $H = \log_2 N$, requiring $O(\log N)$ stack frames.

## Algorithm Flowchart

```mermaid
flowchart TD
    A["Start: maxDepth(root)"]
    B{"Is root == null?"}
    C["Return 0"]
    D["leftDepth = maxDepth(root.left)"]
    E["rightDepth = maxDepth(root.right)"]
    F["Return 1 + max(leftDepth, rightDepth)"]

    A --> B
    B -- "Yes" --> C
    B -- "No" --> D
    D --> E
    E --> F
```
<!-- explanation:end -->
