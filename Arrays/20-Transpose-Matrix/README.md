867. Transpose Matrix

Difficulty: Easy
LeetCode: "867. Transpose Matrix" (https://leetcode.com/problems/transpose-matrix/)

Problem Statement

Given a 2D integer array "matrix", return the transpose of the matrix.

The transpose of a matrix is obtained by flipping the matrix over its main diagonal, switching the matrix's rows and columns.

In simple words:

- Rows become columns.
- Columns become rows.

Examples

Example 1:

- Input: "matrix = [[1,2,3],[4,5,6],[7,8,9]]"
- Output: "[[1,4,7],[2,5,8],[3,6,9]]"

Explanation:

The first row "[1,2,3]" becomes the first column "[1,2,3]" in the transposed matrix, and the remaining rows are converted into columns.

Example 2:

- Input: "matrix = [[1,2,3],[4,5,6]]"
- Output: "[[1,4],[2,5],[3,6]]"

Explanation:

The original matrix has 2 rows and 3 columns. After transposing, it has 3 rows and 2 columns.

Constraints

- "m == matrix.length"
- "n == matrix[i].length"
- "1 <= m, n <= 1000"
- "1 <= m * n <= 10⁵"
- "-10⁹ <= matrix[i][j] <= 10⁹"

---

Approach: Optimal – Using a New Matrix

Intuition

We are given a matrix with "m" rows and "n" columns.

Our task is to convert its rows into columns and its columns into rows.

Instead of modifying the original matrix, we create a new matrix with reversed dimensions.

For example:

Original matrix:

1  2  3
4  5  6

It has:

- 2 rows
- 3 columns

Therefore, the new matrix must have:

- 3 rows
- 2 columns

The important observation is:

"matrix[i][j]" becomes "result[j][i]".

This means:

- The original row index "i" becomes the new column index.
- The original column index "j" becomes the new row index.

Algorithm

1. Find the number of rows using "matrix.length" and store it in "m".
2. Find the number of columns using "matrix[0].length" and store it in "n".
3. Create a new matrix with dimensions "n × m".
4. Use two nested loops:
   - The outer loop traverses the original rows.
   - The inner loop traverses the original columns.
5. Assign each element using "result[j][i] = matrix[i][j]".
6. Return the new transposed matrix.

Complexity Analysis

- Time Complexity: "O(m × n)" – We visit every element of the original matrix exactly once.
- Space Complexity: "O(m × n)" – We create a new matrix to store all the transposed elements.

Key Takeaway

This problem uses 2D Arrays + Matrix Traversal.

Remember the main formula:

"matrix[i][j] → result[j][i]"

The row index becomes the column index, and the column index becomes the row index.

Also, when transposing a matrix, its dimensions change from "m × n" to "n × m".