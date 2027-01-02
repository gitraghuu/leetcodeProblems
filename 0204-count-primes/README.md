<h2><a href="https://leetcode.com/problems/count-primes/">204. Count Primes</a></h2><h3>Medium</h3><hr><p>Given an integer <code>n</code>, return <em>the number of prime numbers that are strictly less than</em> <code>n</code>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> n = 10
<strong>Output:</strong> 4
<strong>Explanation:</strong> There are 4 prime numbers less than 10, they are 2, 3, 5, 7.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> n = 0
<strong>Output:</strong> 0
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> n = 1
<strong>Output:</strong> 0
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>0 &lt;= n &lt;= 5 * 10<sup>6</sup></code></li>
</ul>

<!-- explanation:start -->
## Approach

The code implements the **Sieve of Eratosthenes** algorithm to count primes strictly less than $n$. 

### The Idea
1. If $n \le 2$, there are no primes strictly less than $n$, so the code immediately returns `0`.
2. Assume initially that every integer from $2$ to $n - 1$ is prime. There are $(n - 1) - 2 + 1 = n - 2$ such numbers, so `count` is initialized to $n - 2$.
3. Maintain an array / vector `s` of size $n$ to track the prime status of each number (in Java, `0` indicates prime and `1` indicates composite; in C++, `1` indicates prime and `0` indicates composite).
4. Iterate through integers $i$ starting at $2$ up to $\sqrt{n}$ (checked via $i \times i < n$).
5. If $i$ is still marked as prime:
   - Mark all multiples of $i$ starting from $i \times i$ up to $n - 1$ (stepping by $i$) as composite.
   - For every multiple $j$ that was previously unmarked, update its mark and decrement `count` by $1$.
6. After the loops finish, return `count`.

### Why It Works and Invariant
- **Why start marking at $i \times i$:** Any composite number $k < i \times i$ that has $i$ as a factor must also have a prime factor smaller than $i$. Therefore, $k$ was already marked as composite during an earlier iteration of the outer loop.
- **Loop Invariant:** At the start of each iteration of the outer loop for value $i$, all composite numbers strictly less than $i \times i$ have already been marked in `s`, and `count` accurately reflects $n - 2$ minus the total number of distinct composite values identified so far in the range $[2, n - 1]$. If $s[i]$ is still marked as prime, $i$ has no prime factors less than $i$, proving $i$ is prime.

---

## Dry Run

Let $n = 10$.
- Initial check: $10 \le 2$ is false.
- `count = 10 - 2 = 8` (candidates are $\{2, 3, 4, 5, 6, 7, 8, 9\}$).
- In Java: array `s` initialized to all `0` (where `0` means prime candidate).
- Outer loop condition: $i \times i < 10$.

| Step | `i` | `i * i < n` | `s[i] == 0`? | `j` | `j < n` | `s[j] == 0`? | `s[j]` updated | `count` | Notes |
|:---:|:---:|:---:|:---:|:---:|:---:|:---:|:---:|:---:|:---|
| 1 | 2 | $4 < 10$ (True) | `s[2] == 0` (True) | 4 | $4 < 10$ (True) | `s[4] == 0` (True) | `s[4] = 1` | 7 | Mark 4 as composite |
| 2 | 2 | — | — | 6 | $6 < 10$ (True) | `s[6] == 0` (True) | `s[6] = 1` | 6 | Mark 6 as composite |
| 3 | 2 | — | — | 8 | $8 < 10$ (True) | `s[8] == 0` (True) | `s[8] = 1` | 5 | Mark 8 as composite |
| 4 | 2 | — | — | 10 | $10 < 10$ (False)| — | — | 5 | Inner loop for $i=2$ ends |
| 5 | 3 | $9 < 10$ (True) | `s[3] == 0` (True) | 9 | $9 < 10$ (True) | `s[9] == 0` (True) | `s[9] = 1` | 4 | Mark 9 as composite |
| 6 | 3 | — | — | 12 | $12 < 10$ (False)| — | — | 4 | Inner loop for $i=3$ ends |
| 7 | 4 | $16 < 10$ (False)| — | — | — | — | — | 4 | Outer loop terminates |

Return value: `count = 4` (primes remaining are $2, 3, 5, 7$).

---

## Time Complexity

- **Outer Loop:** Runs for $i$ where $i \times i < n$, meaning $i$ ranges from $2$ up to $\lfloor\sqrt{n}\rfloor$.
- **Inner Loop:** Executes only when $i$ is prime, stepping through multiples of $i$: $i^2, i^2 + i, i^2 + 2i, \dots < n$. The number of steps for a prime $p$ is at most $\frac{n}{p}$.
- **Sum of Operations:** Summing over all primes $p \le \sqrt{n}$ gives $\sum_{p \le \sqrt{n}} \frac{n}{p} \le n \sum_{p \le n} \frac{1}{p}$. By Mertens' second theorem, the sum of reciprocals of primes up to $n$ grows as $O(\log \log n)$.
- **Total Time Complexity:** $\mathcal{O}(n \log \log n)$.

---

## Space Complexity

- **Tracking Array (`s`):** An array of bytes/chars of size $n$ is allocated to store the state of numbers from $0$ to $n - 1$, which requires $n$ bytes.
- **Variables:** A few primitive variables (`n`, `count`, `i`, `j`) take $\mathcal{O}(1)$ auxiliary space.
- **Total Space Complexity:** $\mathcal{O}(n)$.

---

## Algorithm Flowchart

```mermaid
flowchart TD
    A["Start countPrimes(n)"] --> B{"n <= 2?"}
    B -- "Yes" --> C["return 0"]
    B -- "No" --> D["count = n - 2<br>Initialize array s of size n<br>i = 2"]
    D --> E{"i * i < n?"}
    E -- "Yes" --> F{"Is s[i] prime?"}
    F -- "Yes" --> G["j = i * i"]
    F -- "No" --> H["i = i + 1"]
    G --> I{"j < n?"}
    I -- "Yes" --> J{"Is s[j] marked prime?"}
    J -- "Yes" --> K["Mark s[j] as composite<br>count = count - 1"]
    J -- "No" --> L["j = j + i"]
    K --> L
    L --> I
    I -- "No" --> H
    H --> E
    E -- "No" --> M["return count"]
```
<!-- explanation:end -->
