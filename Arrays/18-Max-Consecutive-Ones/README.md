485. Max Consecutive Ones

Difficulty: Easy

LeetCode Link: https://leetcode.com/problems/max-consecutive-ones/

Problem Statement

Given a binary array "nums", return the maximum number of consecutive "1"s in the array.

A binary array contains only "0"s and "1"s.

Examples

Example 1:

- Input: "nums = [1,1,0,1,1,1]"
- Output: "3"
- Explanation: The first two elements form two consecutive "1"s, and the last three elements form three consecutive "1"s. The maximum consecutive ones is 3.

Example 2:

- Input: "nums = [1,0,1,1,0,1]"
- Output: "2"
- Explanation: The maximum consecutive ones is 2.

Constraints

- "1 <= nums.length <= 10^5"
- "nums[i]" is either "0" or "1".

---

Approach 1: Optimal – Single Traversal (Running Count)

Intuition

We need to find the longest continuous sequence of "1"s.

Instead of checking every possible subarray, traverse the array once and maintain two variables:

- "count" – Tracks the current consecutive sequence of "1"s.
- "maxCount" – Stores the maximum number of consecutive "1"s found so far.

Think about what happens when we encounter each element:

- If the element is "1", increase "count" because the consecutive sequence continues.
- Update "maxCount" if the current count is greater than the previous maximum.
- If the element is "0", the consecutive sequence breaks, so reset "count = 0".

After traversing the array, "maxCount" contains the answer.

Steps

1. Initialize "count = 0" to track consecutive ones.
2. Initialize "maxCount = 0" to store the maximum consecutive ones.
3. Traverse the array using a loop.
4. If "nums[i] == 1":
   - Increment "count".
   - Update "maxCount = Math.max(maxCount, count)".
5. Otherwise, reset "count = 0" because the sequence of consecutive ones has broken.
6. After traversing the array, return "maxCount".

Complexity Analysis

- Time Complexity: O(n) – We traverse the array only once.
- Space Complexity: O(1) – We use only two variables.

---

Key Takeaway

- Use a running count to track consecutive ones.
- Reset the current count whenever a zero appears.
- Maintain a maximum count to remember the longest sequence found so far.
- A single traversal is sufficient to solve this problem.

Pattern: Arrays + Single Traversal + Running Count