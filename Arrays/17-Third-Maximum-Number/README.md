 414. Third Maximum Number

Difficulty: Easy

LeetCode Link: https://leetcode.com/problems/third-maximum-number/

Problem Statement

Given an integer array "nums", return the third distinct maximum number in this array.

If the third maximum does not exist, return the maximum number.

Note that the third maximum number must be distinct from the first and second maximum numbers.

Examples

Example 1:

- Input: "nums = [3,2,1]"
- Output: "1"
- Explanation: The distinct maximum numbers are 3, 2, and 1. The third maximum is 1.

Example 2:

- Input: "nums = [1,2]"
- Output: "2"
- Explanation: There are only two distinct numbers, so return the maximum number, 2.

Example 3:

- Input: "nums = [2,2,3,1]"
- Output: "1"
- Explanation: The distinct maximum numbers are 3, 2, and 1. The third maximum is 1.

Constraints

- "1 <= nums.length <= 10^4"
- "-2^31 <= nums[i] <= 2^31 - 1"

---

Approach 1: Optimal – Three Variables (Single Traversal)

Intuition

We need to find the third distinct maximum number without sorting the array.

Instead of sorting, we can maintain the three largest distinct numbers while traversing the array.

Use three variables:

- "first" – Stores the largest distinct number.
- "second" – Stores the second-largest distinct number.
- "third" – Stores the third-largest distinct number.

Initialize all three variables with "Long.MIN_VALUE" to represent that no value has been assigned yet.

We use "long" instead of "int" because "Integer.MIN_VALUE" is a valid input value. Using "Long.MIN_VALUE" allows us to distinguish an unassigned variable from any valid integer.

Steps

1. Initialize "first", "second", and "third" with "Long.MIN_VALUE".
2. Traverse the array using a loop.
3. Check whether the current number is already equal to "first", "second", or "third".
4. If it is already present, skip it because we need distinct maximum numbers.
5. If the current number is greater than "first":
   - Move "second" into "third".
   - Move "first" into "second".
   - Store the current number in "first".
6. Otherwise, if the current number is greater than "second":
   - Move "second" into "third".
   - Store the current number in "second".
7. Otherwise, if the current number is greater than "third", update "third".
8. After traversing the array:
   - If "third" is still "Long.MIN_VALUE", fewer than three distinct numbers exist. Return "first".
   - Otherwise, return "third".

Why Does It Work?

At every iteration, we maintain the three largest distinct numbers encountered so far.

Whenever a larger number appears, the existing values shift down to their next positions.

Duplicate values are skipped, so all three variables represent distinct numbers.

After processing the entire array, "third" contains the third-largest distinct number if it exists.

Complexity Analysis

- Time Complexity: O(n) – We traverse the array only once. Each element requires a constant number of comparisons and updates.
- Space Complexity: O(1) – We use only three variables to maintain the maximum numbers.

---

Key Takeaway

- We do not need to sort the array to find the third maximum.
- Maintain three variables to track the three largest distinct numbers.
- Skip duplicates because the question asks for distinct maximum values.
- Use "Long.MIN_VALUE" as the initial value to safely handle "Integer.MIN_VALUE".
- If the third distinct maximum does not exist, return the largest number.

Pattern: Arrays + Single Traversal + Three Variables