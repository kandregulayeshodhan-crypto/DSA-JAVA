54. Spiral Matrix

Difficulty: Medium
LeetCode: "54. Spiral Matrix" (https://leetcode.com/problems/spiral-matrix/)

Problem Statement

Given an "m × n" matrix, return all elements of the matrix in spiral order.

In simple words, traverse the matrix in this order:

1. Left to Right
2. Top to Bottom
3. Right to Left
4. Bottom to Top

Continue moving in this order until all elements are visited.

Examples

Example 1:

- Input: "matrix = [[1,2,3],[4,5,6],[7,8,9]]"
- Output: "[1,2,3,6,9,8,7,4,5]"

Example 2:

- Input: "matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]"
- Output: "[1,2,3,4,8,12,11,10,9,5,6,7]"

Constraints

- "m == matrix.length"
- "n == matrix[i].length"
- "1 <= m, n <= 10"
- "-100 <= matrix[i][j] <= 100"

---

Approach: Optimal – Boundary Traversal

Intuition

We need to traverse the matrix in spiral order without visiting any element twice.

Instead of using a visited array, we maintain four boundaries:

- "top" – First unvisited row.
- "bottom" – Last unvisited row.
- "left" – First unvisited column.
- "right" – Last unvisited column.

Initially, these boundaries cover the entire matrix.

We traverse the matrix in four directions:

1. Left to Right: Traverse the top row, then increment "top".
2. Top to Bottom: Traverse the right column, then decrement "right".
3. Right to Left: If rows are still available, traverse the bottom row, then decrement "bottom".
4. Bottom to Top: If columns are still available, traverse the left column, then increment "left".

After completing one spiral round, the boundaries move inward.

The "while" loop continues only while there are unvisited rows and columns:

"while(top <= bottom && left <= right)"

This condition ensures that we stop when no unvisited region remains.

Algorithm

1. Find the number of rows "n" and columns "m".
2. Initialize four boundaries:
   - "top = 0"
   - "bottom = n - 1"
   - "left = 0"
   - "right = m - 1"
3. Create an empty result list.
4. Run a while loop while "top <= bottom" and "left <= right".
5. Traverse the top row from left to right and increment "top".
6. Traverse the right column from top to bottom and decrement "right".
7. If "top <= bottom", traverse the bottom row from right to left and decrement "bottom".
8. If "left <= right", traverse the left column from bottom to top and increment "left".
9. Repeat until all elements are visited.
10. Return the result list.

Complexity Analysis

- Time Complexity: "O(m × n)" – Every matrix element is visited exactly once.
- Space Complexity: "O(1)" auxiliary space – We use only four boundary variables. The result list requires "O(m × n)" space.

Key Takeaway

This problem uses 2D Arrays + Matrix Traversal + Boundary Simulation.

Remember the four boundaries:

- "top"
- "bottom"
- "left"
- "right"

The main idea is to traverse the outer layer, shrink the boundaries, and continue until no unvisited region remains.

Important: The two conditional checks prevent duplicate traversal when the remaining matrix has only one row or one column.