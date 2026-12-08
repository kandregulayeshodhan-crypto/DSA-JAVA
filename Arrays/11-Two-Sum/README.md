Two Sum

Platform: LeetCode
Problem ID: 1
Difficulty: Easy
Problem Link: https://leetcode.com/problems/two-sum/

Problem Statement

Given an array of integers "nums" and an integer "target", return the indices of the two numbers such that they add up to the target.

You may assume that each input has exactly one solution, and you cannot use the same element twice.

Examples

Example 1

Input: "nums = [2, 7, 11, 15], target = 9"

Output: "[0, 1]"

Explanation: "nums[0] + nums[1] = 2 + 7 = 9".

Example 2

Input: "nums = [3, 2, 4], target = 6"

Output: "[1, 2]"

Explanation: "nums[1] + nums[2] = 2 + 4 = 6".

Constraints

- "2 <= nums.length <= 10^4"
- "-10^9 <= nums[i] <= 10^9"
- "-10^9 <= target <= 10^9"
- Only one valid answer exists.

---

Approach 1: Brute Force

Logic

1. Traverse the array using an outer loop.
2. Use an inner loop starting from "i + 1" to check every possible pair.
3. Add the two elements.
4. If their sum equals the target, return their indices.
5. If no pair is found, return an empty array.


Complexity Analysis

- Time Complexity: "O(n²)" — in the worst case, every possible pair is checked.
- Auxiliary Space: "O(1)" — no extra data structures are used.

---

Approach 2: Optimal — HashMap

Logic

1. Create a HashMap to store numbers and their indices.
2. Traverse the array from left to right.
3. Calculate the required number using "remaining = target - nums[i]".
4. Check whether the required number already exists in the HashMap.
5. If it exists, return its stored index and the current index.
6. Otherwise, store the current number and its index in the HashMap.
7. Continue until a valid pair is found.

Complexity Analysis

- Time Complexity: "O(n)" — each element is processed once on average.
- Auxiliary Space: "O(n)" — the HashMap stores previously visited elements.

---

Key Concept

- Brute Force: Check every possible pair using two nested loops.
- HashMap: Store previously visited numbers and their indices.
- Complement Technique: Calculate the required number using "target - nums[i]".

Remember: Brute force checks all possible pairs, whereas the optimal HashMap approach searches for the required complement in constant average time, reducing the time complexity from "O(n²)" to "O(n)".
