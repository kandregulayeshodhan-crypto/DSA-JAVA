7. Reverse Integer

Difficulty: Medium
LeetCode: "7. Reverse Integer" (https://leetcode.com/problems/reverse-integer/)

Problem Statement

Given a signed 32-bit integer "x", return the integer obtained by reversing its digits.

If reversing the integer causes the result to go outside the signed 32-bit integer range, return "0".

Assume we cannot store 64-bit integers.

Examples

Example 1:

- Input: "x = 123"
- Output: "321"
- Explanation: Reversing the digits of 123 gives 321.

Example 2:

- Input: "x = -123"
- Output: "-321"
- Explanation: The negative sign is preserved.

Example 3:

- Input: "x = 120"
- Output: "21"
- Explanation: Leading zeroes are removed after reversing.

Constraints

- "-2³¹ <= x <= 2³¹ - 1"

---

Approach: Optimal – Digit Extraction with Overflow Checking

Intuition

We can reverse a number by extracting its last digit one at a time using the modulo operator "%".

For every iteration:

1. Extract the last digit using "x % 10".
2. Add that digit to the reversed number after shifting the existing digits one position left.
3. Remove the last digit from the original number using "x /= 10".

The main challenge is integer overflow.

Java's "int" range is:

- "Integer.MIN_VALUE = -2147483648"
- "Integer.MAX_VALUE = 2147483647"

Before updating "rev", we check whether multiplying it by 10 and adding the next digit would exceed this range.

If overflow is possible, return "0".

Algorithm

1. Initialize "rev = 0" to store the reversed number.
2. Run a loop while "x != 0".
3. Extract the last digit using "digit = x % 10".
4. Check positive overflow:
   - If "rev > Integer.MAX_VALUE / 10", return "0".
   - If "rev == Integer.MAX_VALUE / 10" and "digit > 7", return "0".
5. Check negative overflow:
   - If "rev < Integer.MIN_VALUE / 10", return "0".
   - If "rev == Integer.MIN_VALUE / 10" and "digit < -8", return "0".
6. Update the reversed number using "rev = (rev * 10) + digit".
7. Remove the last digit using "x /= 10".
8. Return "rev" after the loop finishes.

Complexity Analysis

- Time Complexity: "O(log₁₀ |x|)" – We process each digit of the number once.
- Space Complexity: "O(1)" – We use only a constant number of variables.

Key Takeaway

This problem uses Math + Digit Manipulation + Overflow Handling.

Important formulas:

- Extract digit: "digit = x % 10"
- Remove digit: "x = x / 10"
- Reverse number: "rev = (rev * 10) + digit"

Always check integer overflow before updating the reversed number.