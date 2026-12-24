55. Jump Game

Difficulty: Medium
LeetCode: "55. Jump Game" (https://leetcode.com/problems/jump-game/)

Problem Statement

You are given an integer array "nums".

Each element represents the maximum number of steps you can jump forward from that position.

You start at the first index (index 0).

Return "true" if you can reach the last index. Otherwise, return "false".

Examples

Example 1:

- Input: "nums = [2,3,1,1,4]"
- Output: "true"
- Explanation: Jump from index 0 to index 1, then jump to the last index.

Example 2:

- Input: "nums = [3,2,1,0,4]"
- Output: "false"
- Explanation: You will get stuck at index 3 because its value is 0, so you cannot reach the last index.

Constraints

- "1 <= nums.length <= 10⁴"
- "0 <= nums[i] <= 10⁵"

---

Approach: Greedy – Track Maximum Reach

Intuition

We need to determine whether we can reach the last index.

Instead of trying every possible jump, we maintain a variable called "maxReach".

"maxReach" represents the farthest index we can reach so far.

For every index:

1. If the current index is greater than "maxReach", we cannot reach that position. Return "false".
2. Otherwise, calculate how far we can reach from the current index.
3. Update "maxReach" if we can reach a farther position.

If we finish traversing the array without getting stuck, return "true".

Algorithm

1. Initialize "maxReach = 0".
2. Traverse the array using a loop.
3. Check whether "i > maxReach".
   - If true, return "false".
4. Update the farthest reachable position:
   - "maxReach = Math.max(maxReach, i + nums[i])"
5. If the loop completes, return "true".

Complexity Analysis

- Time Complexity: "O(n)" – We traverse the array exactly once.
- Space Complexity: "O(1)" – We use only one extra variable.

Key Takeaway

This problem uses Greedy + Array Traversal.

Remember:

- "maxReach" stores the farthest index reachable so far.
- If "i > maxReach", we cannot reach the current position.
- Otherwise, update the maximum reachable position.

Interview Pattern: When a problem asks whether we can reach the end using jumps, consider tracking the farthest reachable index.