<h2><a href="https://leetcode.com/problems/remove-linked-list-elements/">203. Remove Linked List Elements</a></h2><h3>Easy</h3><hr><p>Given the <code>head</code> of a linked list and an integer <code>val</code>, remove all the nodes of the linked list that has <code>Node.val == val</code>, and return <em>the new head</em>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2021/03/06/removelinked-list.jpg" style="width: 500px; height: 142px;" />
<pre>
<strong>Input:</strong> head = [1,2,6,3,4,5,6], val = 6
<strong>Output:</strong> [1,2,3,4,5]
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> head = [], val = 1
<strong>Output:</strong> []
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> head = [7,7,7,7], val = 7
<strong>Output:</strong> []
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li>The number of nodes in the list is in the range <code>[0, 10<sup>4</sup>]</code>.</li>
	<li><code>1 &lt;= Node.val &lt;= 50</code></li>
	<li><code>0 &lt;= val &lt;= 50</code></li>
</ul>

<!-- explanation:start -->
## Approach
The algorithm uses recursion to traverse the linked list to the end before rebuilding the connections on the way back up the call stack (a post-order traversal). 

1. **Base Case**: If the current node (`head`) is `null`, there are no elements to inspect or remove, so the function returns `null`.
2. **Recursive Step**: The function calls itself on the next node (`head.next`). This processes the remainder of the list first.
3. **Re-linking**: The result of that recursive call—which is the head of the already-filtered sublist—is assigned to `head.next`.
4. **Decision**: 
   - If the current node's value equals `val`, the current node is skipped by returning `head.next` to the caller.
   - If the current node's value does not equal `val`, the current node is retained by returning `head`.

**Invariant**: At the completion of `removeElements(node, val)`, the returned pointer is guaranteed to be the head of a valid linked list starting from `node` onward, containing zero nodes with `val`.

## Dry Run

Input: `head = [1, 6, 2]`, `val = 6`

| Call / Stack Depth | Current Node (`head.val`) | Action | `head.next` set to | Evaluated condition (`head.val == val`) | Return Value |
| :--- | :--- | :--- | :--- | :--- | :--- |
| Call 1 (Depth 1) | `1` | Recurse on `head.next` (node `6`) | Pending | Pending | Pending |
| Call 2 (Depth 2) | `6` | Recurse on `head.next` (node `2`) | Pending | Pending | Pending |
| Call 3 (Depth 3) | `2` | Recurse on `head.next` (`null`) | Pending | Pending | Pending |
| Call 4 (Depth 4) | `null` | Base case triggered: `head == null` | N/A | N/A | `null` |
| Call 3 (Resumed) | `2` | Receive `null` from Call 4 | `null` | `2 == 6` (False) | Node `2` |
| Call 2 (Resumed) | `6` | Receive Node `2` from Call 3 | Node `2` | `6 == 6` (True) | Node `2` (`head.next`) |
| Call 1 (Resumed) | `1` | Receive Node `2` from Call 2 | Node `2` | `1 == 6` (False) | Node `1` (`head`) |

Final result returned to caller: Node `1` -> Node `2` -> `null`.

## Time Complexity
- **$O(n)$**, where $n$ is the number of nodes in the linked list. The recursion visits every node exactly once down to the end of the list, performing $O(1)$ operations (null checks, assignment, and comparison) at each node.

## Space Complexity
- **$O(n)$**, where $n$ is the number of nodes in the linked list. The call stack grows by one frame for each node visited until it reaches the base case (`null`), requiring $n + 1$ stack frames simultaneously.

## Algorithm Flowchart

```mermaid
flowchart TD
    A["removeElements(head, val)"] --> B{"head == null?"}
    B -- Yes --> C["Return null"]
    B -- No --> D["head.next = removeElements(head.next, val)"]
    D --> E{"head.val == val?"}
    E -- Yes --> F["Return head.next"]
    E -- No --> G["Return head"]
```
<!-- explanation:end -->
