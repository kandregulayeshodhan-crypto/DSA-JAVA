9. Palindrome Number

Difficulty: Easy

LeetCode Link: https://leetcode.com/problems/palindrome-number/

Problem Statement

Given an integer "x", return "true" if "x" is a palindrome, and "false" otherwise.

A palindrome number reads the same forward and backward.

Examples

Example 1

Input:

"x = 121"

Output:

"true"

Explanation: 121 reads the same forward and backward.

Example 2

Input:

"x = -121"

Output:

"false"

Explanation: Negative numbers are not palindromes because the negative sign appears only at the beginning.

Example 3

Input:

"x = 10"

Output:

"false"

Explanation: Reversing 10 gives 01, which is not equal to 10.

Constraints

- "-2^31 <= x <= 2^31 - 1"

Approach 1: Brute Force – String Reversal

Intuition

Convert the integer into a String, reverse it, and compare the reversed String with the original String.

Steps

1.If x < 0, return false.

2.Convert the integer into a String.

3.Initialize an empty String to store the reversed value.

4.Traverse the original String from right to left.

5.Append each character to the reversed String.

6.Compare the original and reversed Strings.

7.If both are equal, return true; otherwise, return false.

Complexity Analysis

Time Complexity: O(n²) – repeated String concatenation inside the loop creates new String objects.

Space Complexity: O(n) – additional space is used to store the reversed String.
Here, n represents the number of digits in the integer.


Approach 2 - Optimal - Mathematical Number Reversal

Intution 

Use Mathematical Number Reversal to reverse the given number and compare it with the original number.

1. If "x < 0", return "false" because negative numbers cannot be palindromes.
2. Initialize "rev = 0" to store the reversed number.
3. Store the original number in a temporary variable "temp".
4. Extract the last digit using "x % 10".
5. Append the extracted digit to the reversed number using "rev = rev * 10 + digit".
6. Remove the last digit from "x" using "x /= 10".
7. Repeat until "x" becomes "0".
8. Compare "rev" with "temp".
9. If both are equal, return "true"; otherwise, return "false".

Complexity Analysis

- Time Complexity: "O(log₁₀ n)" because each iteration removes one digit from the number.
- Space Complexity: "O(1)" because only a fixed number of variables are used.
