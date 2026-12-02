Second Largest Element in an Array

Problem Statement

Given an array of integers, find the second largest distinct element in the array. If the second largest element does not exist, return -1.

Platform: GeeksforGeeks
Difficulty: Easy
Topic: Arrays
Pattern: Linear Traversal

Problem Link: https://www.geeksforgeeks.org/problems/second-largest3735/1

---

Example 1

Input: "arr = [12, 35, 1, 10, 34, 1]"

Output: "34"

Explanation: 35 is the largest element and 34 is the second largest distinct element.

Example 2

Input: "arr = [10, 10, 10]"

Output: "-1"

Explanation: There is no second largest distinct element.

---

Approaches

1. Brute Force – Sorting

Intuition:

- Sort the array in ascending order.
- Store the last element as the largest.
- Traverse backwards from the second-last element.
- Find the first element smaller than the largest.
- Return that element.
- If no such element exists, return -1.

Complexity Analysis:

- Time Complexity: O(n log n)
- Space Complexity: Depends on sorting implementation.

2. Better – Two Traversals

Intuition:

- First traversal: Find the largest element.
- Second traversal: Find the largest element smaller than the largest.
- If no second largest element exists, return -1.

Complexity Analysis:

- Time Complexity: O(n)
- Space Complexity: O(1)

3. Optimal – Single Traversal

Intuition:

- Maintain two variables: "largest" and "secondLargest".
- If the current element is greater than the largest:
  - Move the previous largest into secondLargest.
  - Update largest with the current element.
- Otherwise, if the current element is smaller than largest but greater than secondLargest, update secondLargest.
- Return secondLargest if it exists; otherwise return -1.

Complexity Analysis:

- Time Complexity: O(n)
- Space Complexity: O(1)

---

Key Takeaways

- Second largest means the second largest distinct element.
- Duplicate largest elements should not be considered second largest.
- Sorting is not necessary to solve this problem.
- A single traversal can find both largest and second largest.

Important Pattern: Array Traversal
Interview Tip: Whenever you need the largest and second largest elements, think about maintaining two variables and updating them in one traversal.
