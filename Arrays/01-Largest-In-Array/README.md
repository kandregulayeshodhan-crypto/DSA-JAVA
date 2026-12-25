Largest Element in an Array

Problem Statement

Given an array of integers, find the largest element present in the array.

Platform: GeeksforGeeks
Difficulty: Basic
Topic: Arrays
Pattern: Linear Traversal

Problem Link: https://www.geeksforgeeks.org/problems/largest-element-in-array4009/1

---

Example 1

Input: "arr = [2, 5, 1, 3, 0]"

Output: "5"

Explanation: 5 is the largest element in the array.

Example 2

Input: "arr = [8, 10, 5, 7, 9]"

Output: "10"

Explanation: 10 is the largest element in the array.

---

Approaches

1. Brute Force – Sorting

Intuition:

- Sort the array in ascending order.
- The largest element will be at the last index.
- Return the last element.

Complexity Analysis:

- Time Complexity: O(n log n)
- Space Complexity: Depends on sorting implementation.

2. Optimal – Linear Traversal

Intuition:

- Assume the first element is the maximum.
- Traverse the array and compare every element with the current maximum.
- Update the maximum whenever a larger element is found.
- Return the maximum after traversal.

Complexity Analysis:

- Time Complexity: O(n)
- Space Complexity: O(1)

---

Key Takeaways

- Avoid unnecessary sorting when only the largest element is required.
- Maintain a variable to track the maximum element.
- Linear traversal is the optimal approach.

Important Pattern: Array Traversal
