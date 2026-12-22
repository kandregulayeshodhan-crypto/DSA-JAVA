167. Two Sum II – Input Array Is Sorted

Difficulty: Medium
LeetCode: "167. Two Sum II – Input Array Is Sorted" (https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)

Problem Statement

Given a 1-indexed array of integers "numbers" that is already sorted in non-decreasing order, find two numbers whose sum equals the given "target".

Return the indices of the two numbers as an array "[index1, index2]".

- The indices must be 1-based.
- "index1" must be less than "index2".
- Exactly one solution exists.
- You cannot use the same element twice.

Examples

Example 1:

- Input: "numbers = [2,7,11,15], target = 9"
- Output: "[1,2]"
- Explanation: "2 + 7 = 9". The indices are 1 and 2.

Example 2:

- Input: "numbers = [2,3,4], target = 6"
- Output: "[1,3]"
- Explanation: "2 + 4 = 6".

Example 3:

- Input: "numbers = [-1,0], target = -1"
- Output: "[1,2]"
- Explanation: "-1 + 0 = -1".

Constraints

- "2 <= numbers.length <= 3 * 10⁴"
- "-1000 <= numbers[i] <= 1000"
- "numbers" is sorted in non-decreasing order.
- "-1000 <= target <= 1000"
- Exactly one valid solution exists.

---

Approach 1: Brute Force – Nested Loops

Intuition

We need to find two elements whose sum equals the target.

We can check every possible pair using two nested loops.

For each element, compare it with all the elements that come after it. If their sum equals the target, return their 1-based indices.

Algorithm

1. Find the array length and store it in "n".
2. Use the outer loop to select the first element.
3. Use the inner loop to select the second element, starting from "i + 1".
4. Check whether "numbers[i] + numbers[j] == target".
5. If the condition is true, return "[i + 1, j + 1]".
6. If no pair is found, return "[-1, -1]".

Complexity Analysis

- Time Complexity: "O(n²)" – Two nested loops check all possible pairs.
- Space Complexity: "O(1)" – No additional data structure is used.

---

Approach 2: Optimal – Two Pointers

Intuition

The array is already sorted in non-decreasing order.

We can use two pointers to find the required pair without checking every possible combination.

- "left" starts at the beginning of the array.
- "right" starts at the end of the array.

Calculate the sum of both elements.

There are three possibilities:

1. If sum equals target: We found the answer. Return the 1-based indices.
2. If sum is smaller than target: Move "left" forward to get a larger value.
3. If sum is greater than target: Move "right" backward to get a smaller value.

Continue until both pointers meet.

Algorithm

1. Initialize "left = 0".
2. Initialize "right = numbers.length - 1".
3. Run a loop while "left < right".
4. Calculate "sum = numbers[left] + numbers[right]".
5. If "sum == target", return "[left + 1, right + 1]".
6. If "sum < target", increment "left".
7. Otherwise, decrement "right".
8. If no pair is found, return "[-1, -1]".

Complexity Analysis

- Time Complexity: "O(n)" – Each pointer moves through the array at most once.
- Space Complexity: "O(1)" – Only two pointers and a sum variable are used.

Key Takeaway

This problem uses Two Pointers + Sorted Array.

The important observation is that sorting allows us to eliminate unnecessary comparisons.

Remember:

- Sum is smaller than target → Move "left" forward.
- Sum is greater than target → Move "right" backward.
- Sum equals target → Return the answer.

Interview Pattern: Whenever an array is sorted and we need to find two elements satisfying a target sum, consider the Two Pointers technique.