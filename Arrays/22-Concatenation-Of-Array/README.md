1929. Concatenation of Array

Difficulty: Easy
LeetCode: "1929. Concatenation of Array" (https://leetcode.com/problems/concatenation-of-array/)

Problem Statement

Given an integer array "nums" of length "n", create an array "ans" of length "2n" where:

- "ans" consists of two copies of "nums".
- The first "n" elements of "ans" are the elements of "nums".
- The next "n" elements of "ans" are also the elements of "nums".

Return the concatenated array "ans".

In simple words, repeat the original array twice.

Examples

Example 1:

- Input: "nums = [1,2,1]"
- Output: "[1,2,1,1,2,1]"
- Explanation: The original array "[1,2,1]" is repeated twice.

Example 2:

- Input: "nums = [1,3,2,1]"
- Output: "[1,3,2,1,1,3,2,1]"
- Explanation: The original array "[1,3,2,1]" is repeated twice.

Constraints

- "1 <= nums.length <= 1000"
- "1 <= nums[i] <= 1000"

---

Approach: Optimal – Using a New Array and Index Mapping

Intuition

We need to create a new array containing two copies of the original array.

If the original array has "n" elements, the answer array must have "2 * n" elements.

For example:

Original array:

nums = [1, 2, 3]

Required answer:

ans = [1, 2, 3, 1, 2, 3]

We can solve this using a single loop.

For every element at index "i" in the original array, place it in two positions in the answer array:

- "ans[i] = nums[i]" → Places the element in the first half.
- "ans[n + i] = nums[i]" → Places the same element in the second half.

This way, each element is copied twice during one iteration.

Algorithm

1. Find the length of the original array using "nums.length" and store it in "n".
2. Create a new array of size "2 * n".
3. Traverse the original array using a loop from "i = 0" to "i < n".
4. Copy the current element into the first half using "ans[i] = nums[i]".
5. Copy the same element into the second half using "ans[n + i] = nums[i]".
6. Return the answer array.

Complexity Analysis

- Time Complexity: "O(n)" – We traverse the original array once and perform two assignments in each iteration.
- Space Complexity: "O(n)" – We create a new array of size "2n", which requires "O(n)" additional space.

Key Takeaway

This problem uses Arrays + Index Mapping.

Remember:

- Original array size = "n"
- Result array size = "2 * n"
- First copy: "ans[i] = nums[i]"
- Second copy: "ans[n + i] = nums[i]"

The key idea is that one loop can copy each element into both halves of the result array.