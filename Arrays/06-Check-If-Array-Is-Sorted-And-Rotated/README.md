Check if Array Is Sorted and Rotated

Problem Statement

Given an array of integers, return "true" if the array was originally sorted in non-decreasing order and then rotated some number of positions (including zero). Otherwise, return "false".

Platform: LeetCode
Difficulty: Easy
Topic: Arrays
Pattern: Circular Array / Counting Descending Pairs

Problem Link: https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/

---

Example 1

Input: "nums = [3, 4, 5, 1, 2]"

Output: "true"

Explanation: The original sorted array "[1, 2, 3, 4, 5]" was rotated.

Example 2

Input: "nums = [2, 1, 3, 4]"

Output: "false"

Explanation: The array cannot be obtained by rotating a sorted array.

Example 3

Input: "nums = [1, 2, 3]"

Output: "true"

Explanation: The array is already sorted, so zero rotations are also valid.

---

Approaches

1. Brute Force – Try Every Rotation

Intuition:

- Consider every index as a possible starting point.
- Treat the array as circular using modulo ("%").
- Check whether all elements are in non-decreasing order from that starting point.
- If any rotation is sorted, return true.
- Otherwise, return false.

Complexity Analysis:

- Time Complexity: O(n²)
- Space Complexity: O(1)

2. Optimal – Count Descending Pairs

Intuition:

- Traverse the array and compare each element with its next element.
- Use modulo ("% n") to compare the last element with the first element.
- Count how many times the current element is greater than the next element.
- If the count is at most 1, return true.
- Otherwise, return false.

Complexity Analysis:

- Time Complexity: O(n)
- Space Complexity: O(1)

---

Key Takeaways

- A sorted and rotated array can have at most one descending pair.
- Use modulo ("% n") to handle circular comparisons.
- The optimal approach requires only one traversal.
- Equal adjacent elements are allowed because the array is sorted in non-decreasing order.

Important Pattern: Circular Array / Counting Descending Pairs

Interview Tip: Whenever a problem mentions a rotated sorted array, think about circular traversal and the relationship between the last and first elements.
