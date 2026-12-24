48. Rotate Image

Difficulty: Medium

LeetCode Link: https://leetcode.com/problems/rotate-image/

Problem Statement

Given an "n x n" 2D matrix, rotate the matrix 90 degrees clockwise.

The rotation must be done in place.

Example

Input:

matrix = [[1,2,3],
          [4,5,6],
          [7,8,9]]

Output:

[[7,4,1],
 [8,5,2],
 [9,6,3]]

Explanation:

The matrix is rotated 90 degrees clockwise.

Constraints

- "n == matrix.length == matrix[i].length"
- "1 <= n <= 20"

Approach 1: Brute Force – Using a New Matrix

Intuition

We need to rotate the matrix 90 degrees clockwise.

Instead of modifying the original matrix directly, we create a new matrix to store the rotated elements.

The element at position "matrix[i][j]" moves to "ans[j][n-1-i]".

Steps

1. Create a new "n x n" matrix.
2. Traverse the original matrix using two loops.
3. Place each element at "ans[j][n-1-i]".
4. Copy all elements from the new matrix back into the original matrix.

Complexity Analysis

- Time Complexity: "O(n²)" – We traverse the matrix twice, once to rotate and once to copy.
- Auxiliary Space: "O(n²)" – We use a new matrix to store the rotated elements.

Approach 2: Optimal – Transpose + Reverse Each Row

Intuition

We can rotate the matrix 90 degrees clockwise without creating another matrix.

We perform two operations:

1. Transpose the matrix: Convert rows into columns by swapping "matrix[i][j]" with "matrix[j][i]".
2. Reverse each row: Reverse every row to get the 90-degree clockwise rotation.

Steps

1. Traverse only the upper triangle of the matrix using "j = i + 1" to avoid swapping the same pair twice.
2. Swap "matrix[i][j]" with "matrix[j][i]" to transpose the matrix.
3. For each row, initialize two pointers: "left = 0" and "right = n - 1".
4. Swap the elements at "left" and "right".
5. Move "left" forward and "right" backward until they meet.

Complexity Analysis

- Time Complexity: "O(n²)" – Transposing takes "O(n²)" and reversing all rows takes "O(n²)".
- Auxiliary Space: "O(1)" – We modify the original matrix using only temporary variables.

Key Takeaway

A 90-degree clockwise rotation can be achieved using:

Transpose + Reverse Each Row

This approach rotates the matrix in place without using an additional matrix.