9. Palindrome Number

LeetCode Problem: "9. Palindrome Number" (https://leetcode.com/problems/palindrome-number/)

Difficulty: Easy

Pattern: Mathematical / Number Reversal

Problem

Given an integer "x", return "true" if "x" is a palindrome, otherwise return "false".

A palindrome number reads the same forward and backward.

Examples

Example 1:

- Input: "x = 121"
- Output: "true"
- Explanation: 121 reads the same forward and backward.

Example 2:

- Input: "x = -121"
- Output: "false"
- Explanation: Negative numbers are not palindromes because the negative sign appears only at the beginning.

Example 3:

- Input: "x = 10"
- Output: "false"
- Explanation: Reversing 10 gives 01, which is not equal to 10.

Approach: Reverse the Number

Intuition

A palindrome number remains the same when its digits are reversed.

Instead of converting the number into a string, we can reverse it mathematically using "%" and "/" operators.

1. If the number is negative, return "false" because negative numbers cannot be palindromes.
2. Store the original number in a temporary variable because we will modify "x".
3. Initialize "rev = 0" to store the reversed number.
4. Extract the last digit using "x % 10".
5. Append the extracted digit to the reversed number using "rev = rev * 10 + digit".
6. Remove the last digit from "x" using "x /= 10".
7. Repeat until "x" becomes 0.
8. Compare the reversed number with the original number.
9. If both are equal, return "true"; otherwise, return "false".

Dry Run

Input: "x = 121"

Iteration| Digit| Reversed number| Remaining x
1| 1| 1| 12
2| 2| 12| 1
3| 1| 121| 0

Final comparison:

- Original number = 121
- Reversed number = 121
- Both are equal.

Output: "true"

Complexity Analysis

Time Complexity: O(log₁₀ n)

- Each iteration removes one digit from the number.
- An integer with "d" digits requires "d" iterations.
- Therefore, the time complexity is O(log₁₀ n).

Space Complexity: O(1)

- Only a fixed number of variables are used.
- No additional array, string, or data structure is required.

Key Concepts Learned

- Mathematical number manipulation
- Modulo operator ("%") to extract the last digit
- Integer division ("/") to remove the last digit
- Number reversal
- Temporary variables to preserve original values
- While loop
- Conditional statements

Important Edge Cases

Input| Output| Reason
"121"| "true"| Same forward and backward
"-121"| "false"| Negative number
"10"| "false"| Reversed number is 01
"0"| "true"| Single-digit number
"1221"| "true"| Same forward and backward

Key Takeaway

To check whether a number is a palindrome, reverse its digits mathematically and compare the reversed number with the original number.
