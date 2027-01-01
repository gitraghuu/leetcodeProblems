<h2><a href="https://leetcode.com/problems/merge-k-sorted-lists/">23. Merge k Sorted Lists</a></h2><h3>Hard</h3><hr><p>You are given an array of <code>k</code> linked-lists <code>lists</code>, each linked-list is sorted in ascending order.</p>

<p><em>Merge all the linked-lists into one sorted linked-list and return it.</em></p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> lists = [[1,4,5],[1,3,4],[2,6]]
<strong>Output:</strong> [1,1,2,3,4,4,5,6]
<strong>Explanation:</strong> The linked-lists are:
[
  1-&gt;4-&gt;5,
  1-&gt;3-&gt;4,
  2-&gt;6
]
merging them into one sorted linked list:
1-&gt;1-&gt;2-&gt;3-&gt;4-&gt;4-&gt;5-&gt;6
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> lists = []
<strong>Output:</strong> []
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> lists = [[]]
<strong>Output:</strong> []
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>k == lists.length</code></li>
	<li><code>0 &lt;= k &lt;= 10<sup>4</sup></code></li>
	<li><code>0 &lt;= lists[i].length &lt;= 500</code></li>
	<li><code>-10<sup>4</sup> &lt;= lists[i][j] &lt;= 10<sup>4</sup></code></li>
	<li><code>lists[i]</code> is sorted in <strong>ascending order</strong>.</li>
	<li>The sum of <code>lists[i].length</code> will not exceed <code>10<sup>4</sup></code>.</li>
</ul>

<!-- explanation:start -->
## Java Implementation

### Approach
The code collects every integer from every linked list into a single `ArrayList<Integer>`. It then sorts that list with `Collections.sort`. Finally, it walks through the sorted list, creating a new `ListNode` for each value and linking them together with a dummy head and a tail pointer. It returns `dummy.next`, which is the head of the merged sorted list (or `null` if there were no values).

### Dry Run
Input: `lists = [[1,4,5],[1,3,4],[2,6]]`

1. `lst` starts empty: `[]`
2. List 0: `1 -> 4 -> 5`  
   Add `1`, `4`, `5` → `lst = [1, 4, 5]`
3. List 1: `1 -> 3 -> 4`  
   Add `1`, `3`, `4` → `lst = [1, 4, 5, 1, 3, 4]`
4. List 2: `2 -> 6`  
   Add `2`, `6` → `lst = [1, 4, 5, 1, 3, 4, 2, 6]`
5. `Collections.sort(lst)` → `lst = [1, 1, 2, 3, 4, 4, 5, 6]`
6. `dummy = new ListNode(0)`, `tail = dummy`
7. Iterate over sorted values and append new nodes:
   - `1`: `dummy -> 1`, tail moves to first `1`
   - `1`: `... -> 1 -> 1`
   - `2`: `... -> 1 -> 1 -> 2`
   - `3`: `... -> 2 -> 3`
   - `4`: `... -> 3 -> 4`
   - `4`: `... -> 4 -> 4`
   - `5`: `... -> 4 -> 5`
   - `6`: `... -> 5 -> 6`
8. Return `dummy.next` → `1 -> 1 -> 2 -> 3 -> 4 -> 4 -> 5 -> 6`

### Time Complexity
Let `n` be the total number of nodes across all lists.
- Traversing all lists and copying values: `O(n)`
- Sorting the collected values: `O(n log n)`
- Building the new linked list: `O(n)`

Total: **`O(n log n)`**

### Space Complexity
- `ArrayList<Integer> lst`: **`O(n)`**
- New output linked list nodes: **`O(n)`**
- Pointers (`dummy`, `tail`, `temp`): **`O(1)`**

Total auxiliary space (excluding output): **`O(n)`**  
Total space including output: **`O(n)`**

### Issues
- **Inefficiency:** The code ignores the fact that each input list is already sorted. It flattens everything and sorts from scratch (`O(n log n)`) instead of merging sorted inputs (e.g., `O(n log k)`).
- **Extra allocation:** It allocates brand-new `ListNode` objects for every value rather than reusing existing nodes. This is not a bug, but it uses more memory than necessary.
- No functional bug for the given constraints; empty `lists` or lists containing empty linked lists correctly return `null`.

---

## C++ Implementation

### Approach
The code collects every integer from every linked list into a single `vector<int>`. It then sorts that vector with `std::sort`. Finally, it walks through the sorted vector, creating a new `ListNode` for each value and linking them together with a dummy head and a tail pointer. It returns `dummy->next`, which is the head of the merged sorted list (or `nullptr` if there were no values).

### Dry Run
Input: `lists = [[1,4,5],[1,3,4],[2,6]]`

1. `arr` starts empty: `[]`
2. List 0: `1 -> 4 -> 5`  
   Push `1`, `4`, `5` → `arr = [1, 4, 5]`
3. List 1: `1 -> 3 -> 4`  
   Push `1`, `3`, `4` → `arr = [1, 4, 5, 1, 3, 4]`
4. List 2: `2 -> 6`  
   Push `2`, `6` → `arr = [1, 4, 5, 1, 3, 4, 2, 6]`
5. `sort(arr.begin(), arr.end())` → `arr = [1, 1, 2, 3, 4, 4, 5, 6]`
6. `dummy = new ListNode(0)`, `tail = dummy`
7. Iterate over sorted values and append new nodes:
   - `1`: `dummy -> 1`, tail moves to first `1`
   - `1`: `... -> 1 -> 1`
   - `2`: `... -> 1 -> 1 -> 2`
   - `3`: `... -> 2 -> 3`
   - `4`: `... -> 3 -> 4`
   - `4`: `... -> 4 -> 4`
   - `5`: `... -> 4 -> 5`
   - `6`: `... -> 5 -> 6`
8. Return `dummy->next` → `1 -> 1 -> 2 -> 3 -> 4 -> 4 -> 5 -> 6`

### Time Complexity
Let `n` be the total number of nodes across all lists.
- Traversing all lists and copying values: `O(n)`
- Sorting the collected values: `O(n log n)`
- Building the new linked list: `O(n)`

Total: **`O(n log n)`**

### Space Complexity
- `vector<int> arr`: **`O(n)`**
- New output linked list nodes: **`O(n)`**
- Pointers (`dummy`, `tail`, `temp`): **`O(1)`**

Total auxiliary space (excluding output): **`O(n)`**  
Total space including output: **`O(n)`**

### Issues
- **Inefficiency:** The code ignores the fact that each input list is already sorted. It flattens everything and sorts from scratch (`O(n log n)`) instead of merging sorted inputs (e.g., `O(n log k)`).
- **Extra allocation:** It allocates brand-new `ListNode` objects for every value rather than reusing existing nodes. This is not a bug, but it uses more memory than necessary.
- No functional bug for the given constraints; empty `lists` or lists containing empty linked lists correctly return `nullptr`.

## Algorithm Flowchart

```mermaid
graph TD
    A["Start"] --> B["Initialize empty container (ArrayList/vector)"]
    B --> C["Iterate over each linked list in lists"]
    C --> D["Traverse current list node by node"]
    D --> E["Append node value to container"]
    E --> F["Move to next node"]
    F --> G{"More nodes in current list?"}
    G -- yes --> D
    G -- no --> H{"More lists in array?"}
    H -- yes --> C
    H -- no --> I["Sort container in ascending order"]
    I --> J["Create dummy node and tail pointer"]
    J --> K["Iterate over sorted container"]
    K --> L["Create new ListNode with value"]
    L --> M["Link tail.next to new node"]
    M --> N["Advance tail to new node"]
    N --> O{"More values in container?"}
    O -- yes --> K
    O -- no --> P["Return dummy.next"]
    P --> Q["End"]
```
<!-- explanation:end -->
