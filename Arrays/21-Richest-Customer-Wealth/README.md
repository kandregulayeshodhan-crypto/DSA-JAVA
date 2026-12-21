1672. Richest Customer Wealth

Difficulty: Easy
LeetCode: "1672. Richest Customer Wealth" (https://leetcode.com/problems/richest-customer-wealth/)

Problem Statement

You are given an "m × n" integer array "accounts", where "accounts[i][j]" represents the amount of money the "i-th" customer has in the "j-th" bank.

A customer's wealth is the total amount of money they have in all their bank accounts.

Return the wealth of the richest customer.

In simple words:

- Each row represents one customer.
- Each element in that row represents money in one bank.
- Calculate the total wealth of every customer.
- Return the maximum wealth.

Examples

Example 1:

- Input: "accounts = [[1,2,3],[3,2,1]]"
- Output: "6"
- Explanation:
  - Customer 1: "1 + 2 + 3 = 6"
  - Customer 2: "3 + 2 + 1 = 6"
  - Maximum wealth is "6".

Example 2:

- Input: "accounts = [[1,5],[7,3],[3,5]]"
- Output: "10"
- Explanation:
  - Customer 1: "1 + 5 = 6"
  - Customer 2: "7 + 3 = 10"
  - Customer 3: "3 + 5 = 8"
  - Maximum wealth is "10".

Example 3:

- Input: "accounts = [[2,8,7],[7,1,3],[1,9,5]]"
- Output: "17"
- Explanation:
  - Customer 1: "2 + 8 + 7 = 17"
  - Customer 2: "7 + 1 + 3 = 11"
  - Customer 3: "1 + 9 + 5 = 15"
  - Maximum wealth is "17".

Constraints

- "m == accounts.length"
- "n == accounts[i].length"
- "1 <= m, n <= 50"
- "1 <= accounts[i][j] <= 100"

---

Approach: Optimal – Row Sum and Maximum Tracking

Intuition

The problem asks us to find the richest customer.

Since each row represents one customer, we can calculate the total wealth of each customer by adding all the elements in that row.

But calculating the sum alone is not enough. We need to find the maximum sum among all customers.

So, we maintain two variables:

- "sum": Stores the total wealth of the current customer.
- "max": Stores the maximum wealth found so far.

For every row, calculate its sum and update "max" if the current customer's wealth is greater.

Algorithm

1. Find the number of customers using "accounts.length" and store it in "m".
2. Find the number of banks using "accounts[0].length" and store it in "n".
3. Initialize "max = 0" to track the richest customer's wealth.
4. Traverse each customer using the outer loop.
5. Initialize "sum = 0" for each customer.
6. Use the inner loop to add all bank balances of the current customer.
7. After calculating the row sum, update the maximum using "max = Math.max(max, sum)".
8. After processing all customers, return "max".

Complexity Analysis

- Time Complexity: "O(m × n)" – We visit every element in the 2D array exactly once.
- Space Complexity: "O(1)" – We use only two variables, "sum" and "max", without creating an additional data structure.

Key Takeaway

This problem uses 2D Arrays + Row Sum + Maximum Tracking.

Remember:

- Each row represents one customer.
- Calculate the sum of each row.
- Track the maximum row sum.

The main idea is to combine nested loops, row traversal, and maximum tracking.