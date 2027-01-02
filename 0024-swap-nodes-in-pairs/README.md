<h2><a href="https://leetcode.com/problems/swap-nodes-in-pairs/">24. Swap Nodes in Pairs</a></h2><h3>Medium</h3><hr><p>Given a&nbsp;linked list, swap every two adjacent nodes and return its head. You must solve the problem without&nbsp;modifying the values in the list&#39;s nodes (i.e., only nodes themselves may be changed.)</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">head = [1,2,3,4]</span></p>

<p><strong>Output:</strong> <span class="example-io">[2,1,4,3]</span></p>

<p><strong>Explanation:</strong></p>

<p><img alt="" src="https://assets.leetcode.com/uploads/2020/10/03/swap_ex1.jpg" style="width: 422px; height: 222px;" /></p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">head = []</span></p>

<p><strong>Output:</strong> <span class="example-io">[]</span></p>
</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">head = [1]</span></p>

<p><strong>Output:</strong> <span class="example-io">[1]</span></p>
</div>

<p><strong class="example">Example 4:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">head = [1,2,3]</span></p>

<p><strong>Output:</strong> <span class="example-io">[2,1,3]</span></p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li>The number of nodes in the&nbsp;list&nbsp;is in the range <code>[0, 100]</code>.</li>
	<li><code>0 &lt;= Node.val &lt;= 100</code></li>
</ul>

<!-- explanation:start -->
## Approach

The algorithm uses recursion to solve the problem by breaking the list into pairs:

1. **Base Case:** If the list is empty (`head == null`) or has only one node (`head.next == null`), no swap can occur, so the function returns `head` directly.
2. **Recursive Step:** When at least two nodes exist:
   - Identify the first node as `head` and the second node as `temp` (`head.next`).
   - Recursively call `swapPairs` on the rest of the list starting at the third node (`head.next.next`).
   - Attach the head of the swapped remaining list to `head.next`.
   - Point `temp.next` back to `head`, placing `temp` before `head`.
   - Return `temp`, which is the new head of the swapped pair.

**Invariant:** At any recursive level, after `swapPairs` returns, the sublist starting from the third node is completely swapped in pairs, and `temp` is the head of the newly swapped two-node group whose tail connects to that swapped sublist.

## Dry Run

Consider the input list: `[1 -> 2 -> 3 -> 4]`

| Step / Call Depth | `head` | `head.next` | `temp` | Action / Operation | Returned Value |
| :--- | :--- | :--- | :--- | :--- | :--- |
| Call 1 (enter) | `1` | `2` | — | `head != null` and `head.next != null`; assign `temp = 2` | Pending |
| Call 2 (enter) | `3` | `4` | — | `head != null` and `head.next != null`; assign `temp = 4` | Pending |
| Call 3 (enter) | `null` | — | — | Base case: `head == null` | `null` |
| Call 2 (resume) | `3` | `4` | `4` | `head.next = null`; `temp.next = 3` (list: `4 -> 3 -> null`) | Node `4` |
| Call 1 (resume) | `1` | `2` | `2` | `head.next = 4`; `temp.next = 1` (list: `2 -> 1 -> 4 -> 3 -> null`) | Node `2` |

Final returned list: `[2 -> 1 -> 4 -> 3]`

## Time Complexity

- **$O(N)$**, where $N$ is the number of nodes in the linked list. 
- The algorithm processes two nodes at each recursive level, resulting in $\lceil N/2 \rceil$ recursive calls. Inside each call, pointer assignments take $O(1)$ constant time. Thus, the total time is proportional to $N$.

## Space Complexity

- **$O(N)$**, where $N$ is the number of nodes in the linked list. 
- Each recursive call is placed onto the execution call stack. Since the depth of the recursive call tree is $N/2$, the stack memory consumed scales linearly with the number of nodes.

## Algorithm Flowchart

```mermaid
flowchart TD
    A["swapPairs(head)"] --> B{"head == null or head.next == null?"}
    B -- "Yes" --> C["Return head"]
    B -- "No" --> D["temp = head.next"]
    D --> E["result = swapPairs(head.next.next)"]
    E --> F["head.next = result"]
    F --> G["temp.next = head"]
    G --> H["Return temp"]
```
<!-- explanation:end -->
