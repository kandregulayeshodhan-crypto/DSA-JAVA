455. Assign Cookies

Difficulty: Easy

LeetCode Link: https://leetcode.com/problems/assign-cookies/

Problem Statement

Assume you are a parent trying to give cookies to children.

Each child "g[i]" has a greed factor, which represents the minimum cookie size required to satisfy that child.

Each cookie "s[j]" has a size.

If "s[j] >= g[i]", the child can be satisfied with that cookie.

Each child can receive at most one cookie, and each cookie can be assigned to at most one child.

Return the maximum number of content children.

Examples

Example 1:

- Input: "g = [1,2,3]", "s = [1,1]"
- Output: "1"
- Explanation: Only the child with greed factor 1 can be satisfied.

Example 2:

- Input: "g = [1,2]", "s = [1,2,3]"
- Output: "2"
- Explanation: The child with greed factor 1 receives a cookie of size 1, and the child with greed factor 2 receives a cookie of size 2.

Constraints

- "1 <= g.length <= 3 * 10^4"
- "0 <= s.length <= 3 * 10^4"
- "1 <= g[i], s[j] <= 2^31 - 1"

---

Approach 1: Brute Force – Nested Loops

Intuition

For every child, try to find a cookie that is large enough to satisfy them.

We use a boolean array to keep track of which cookies have already been assigned.

- If a cookie is unused and its size is greater than or equal to the child's greed factor, assign it.
- Mark that cookie as used so it cannot be assigned again.
- Increase the satisfied children count.

Important: This original-order assignment is a brute-force attempt, but it does not guarantee the maximum number of satisfied children for every input.

Steps

1. Create a boolean array "used" to track assigned cookies.
2. Initialize "count = 0".
3. Use the outer loop to traverse each child.
4. Use the inner loop to search for a suitable cookie.
5. Check whether the cookie is unused and "s[j] >= g[i]".
6. If both conditions are satisfied:
   - Mark "used[j] = true".
   - Increment "count".
   - Break the inner loop because the child has received a cookie.
7. Return "count".

Complexity Analysis

- Time Complexity: O(n × m) – For every child, we may traverse all cookies.
- Space Complexity: O(m) – The boolean array stores the assignment status of cookies.

---

Approach 2: Optimal – Greedy + Sorting + Two Pointers

Intuition

Instead of assigning cookies in their original order, first sort both arrays.

Think about the goal: We want to satisfy as many children as possible.

A good strategy is:

Give the smallest suitable cookie to the child with the smallest greed factor.

Why?

- If a small cookie can satisfy a child, we should not waste a bigger cookie on that child.
- We can save bigger cookies for children who have higher greed factors.

We use two pointers:

- "i" – Tracks the current child in the sorted greed array.
- "j" – Tracks the current cookie in the sorted cookie array.

Steps

1. Sort the greed array "g".
2. Sort the cookie array "s".
3. Initialize "i = 0", "j = 0", and "count = 0".
4. Run a while loop while "i < g.length" and "j < s.length".
5. Compare the current cookie size "s[j]" with the current child's greed factor "g[i]".
6. If "s[j] >= g[i]":
   - The cookie can satisfy the child.
   - Increment "count".
   - Move both pointers forward.
7. Otherwise:
   - The cookie is too small for the current child.
   - Move only "j" forward to try a bigger cookie.
8. Return "count".

Complexity Analysis

- Time Complexity: O(n log n + m log m) – Sorting both arrays takes O(n log n + m log m), and the two-pointer traversal takes O(n + m).
- Space Complexity: Depends on the sorting implementation – The two-pointer traversal itself uses O(1) extra space.

---

Key Takeaway

- Brute Force: Use nested loops and a boolean array to track assigned cookies. The original-order assignment does not always guarantee the maximum count.
- Optimal: Sort both arrays and use two pointers to assign the smallest suitable cookie to each child.
- The greedy strategy avoids wasting larger cookies on children with smaller greed factors.

Pattern: Greedy + Sorting + Two Pointers