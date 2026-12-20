66. Plus One

Difficulty: Easy

LeetCode Link: https://leetcode.com/problems/plus-one/

Problem Statement

You are given a large integer represented as an integer array "digits", where each "digits[i]" is the ith digit of the integer.

The digits are ordered from most significant to least significant, from left to right.

Increment the large integer by one and return the resulting array of digits.

Examples

Example 1

Input:

"digits = [1,2,3]"

Output:

"[1,2,4]"

Explanation: The array represents 123. Incrementing it by one gives 124.

Example 2

Input:

"digits = [4,3,2,1]"

Output:

"[4,3,2,2]"

Explanation: The array represents 4321. Incrementing it by one gives 4322.

Example 3

Input:

"digits = [9]"

Output:

"[1,0]"

Explanation: Incrementing 9 by one gives 10, so a new array of length 2 is required.

Constraints

- "1 <= digits.length <= 100"
- "0 <= digits[i] <= 9"
- "digits" does not contain any leading zeros.

Approach

Use a Right-to-Left Traversal to add one to the number while handling carry.

1. Start traversing the array from the last index because we need to increment the least significant digit first.
2. Check whether the current digit is less than 9.
3. If the digit is less than 9:
   - Increment the current digit by one.
   - Return the updated array because no further carry is required.
4. If the digit is 9:
   - Change the current digit to 0.
   - Continue moving towards the left because a carry must be added to the previous digit.
5. If the loop finishes, it means all digits were 9.
6. Create a new array with a length one greater than the original array.
7. Set the first element to 1. The remaining elements are automatically initialized to 0.
8. Return the new array.

Complexity Analysis

- Time Complexity: "O(n)" because in the worst case, we traverse all digits once.
- Space Complexity: "O(1)" auxiliary space when the existing array is updated. In the all-9s case, a new array of size "n + 1" is created, requiring "O(n)" extra space.
