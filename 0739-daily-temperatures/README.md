<h2><a href="https://leetcode.com/problems/daily-temperatures/">739. Daily Temperatures</a></h2><h3>Medium</h3><hr><p>Given an array of integers <code>temperatures</code> represents the daily temperatures, return <em>an array</em> <code>answer</code> <em>such that</em> <code>answer[i]</code> <em>is the number of days you have to wait after the</em> <code>i<sup>th</sup></code> <em>day to get a warmer temperature</em>. If there is no future day for which this is possible, keep <code>answer[i] == 0</code> instead.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<pre><strong>Input:</strong> temperatures = [73,74,75,71,69,72,76,73]
<strong>Output:</strong> [1,1,4,2,1,1,0,0]
</pre><p><strong class="example">Example 2:</strong></p>
<pre><strong>Input:</strong> temperatures = [30,40,50,60]
<strong>Output:</strong> [1,1,1,0]
</pre><p><strong class="example">Example 3:</strong></p>
<pre><strong>Input:</strong> temperatures = [30,60,90]
<strong>Output:</strong> [1,1,0]
</pre>
<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;=&nbsp;temperatures.length &lt;= 10<sup>5</sup></code></li>
	<li><code>30 &lt;=&nbsp;temperatures[i] &lt;= 100</code></li>
</ul>

<!-- explanation:start -->
## Approach
The algorithm walks through the temperature array once while maintaining a **stack** that stores indices of days whose next warmer day has not been found yet.  
For each current day `i`  

1. While the stack is not empty **and** the temperature at the index on the top of the stack is **lower** than `temperatures[i]`, the day on the top of the stack has found its next warmer day – which is day `i`.  
2. The waiting time for that day is `i - stack.top()`. We write this value into the result array at the stored index and pop the index from the stack.  
3. After processing all such lower‑temperature days, we push the current index `i` onto the stack because its next warmer day (if any) is still unknown.

When the loop finishes, every index that remains in the stack never sees a warmer temperature; their result stays `0` as initialized.

---

## Dry Run (small example)

Take `temperatures = [73, 74, 75, 71]`.

| i | temperatures[i] | Stack (top→bottom) | Action(s) | res after actions |
|---|----------------|-------------------|-----------|-------------------|
| 0 | 73 | [] | push 0 | [0,0,0,0] |
| 1 | 74 | [0] | 73 < 74 → res[0]=1‑0=1, pop 0 → [] ; push 1 | [1,0,0,0] |
| 2 | 75 | [1] | 74 < 75 → res[1]=2‑1=1, pop 1 → [] ; push 2 | [1,1,0,0] |
| 3 | 71 | [2] | 75 > 71 → nothing; push 3 | [1,1,0,0] |

Result = `[1,1,0,0]`, which matches the expected output.

---

## Time Complexity
Each index is **pushed** onto the stack exactly once and **popped** at most once. All operations inside the loop are O(1).  
Therefore the total running time is **O(n)** where *n* = `temperatures.length`.

---

## Space Complexity
The result vector stores *n* integers → O(n).  
The stack holds at most *n* indices in the worst case (e.g., a strictly decreasing temperature sequence) → O(n).  
Overall space usage is **O(n)**.

---

## Bug / Inefficiency Check
* The code correctly handles all edge cases (monotonic decreasing, strictly increasing, single element).  
* No off‑by‑one errors: `res[st.top()] = i - st.top();` uses the correct indices.  
* The stack is emptied only for indices whose warmer day has been found, so no index is written twice.  
* The implementation uses the standard stack container; in Java `Stack` is thread‑safe but still provides O(1) amortized push/pop, so it is acceptable for this problem.  
* No measurable inefficiency beyond the intended O(n) algorithm.

---

## Flowchart
```mermaid
flowchart TD
    "Initialize result array" --> "Create empty stack"
    "Create empty stack" --> "Iterate i from 0 to n-1"
    "Iterate i..." --> "While stack not empty AND temperatures[stack.top()] < temperatures[i]"
    "While..." --> "Set res[stack.top()] = i - stack.top()"
    "Set res..." --> "Pop stack"
    "Pop stack" --> "End while"
    "End while" --> "Push i onto stack"
    "Push i..." --> "Next iteration"
    "Next iteration" --> "Return result array"
```
Each node label is enclosed in double quotes as required.
<!-- explanation:end -->
