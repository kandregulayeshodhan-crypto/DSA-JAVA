125. Valid Palindrome

Difficulty: Easy

LeetCode Link: https://leetcode.com/problems/valid-palindrome/

Problem Statement

Given a string "s", determine whether it is a palindrome, considering only alphanumeric characters and ignoring cases.

A palindrome is a string that reads the same forward and backward.

Examples

Example 1

Input:

"s = "A man, a plan, a canal: Panama""

Output:

"true"

Explanation: After removing spaces and special characters and converting to lowercase, the string becomes ""amanaplanacanalpanama"", which reads the same forward and backward.

Example 2

Input:

"s = "race a car""

Output:

"false"

Explanation: After cleaning the string, it becomes ""raceacar"", which is not a palindrome.

Example 3

Input:

"s = " ""

Output:

"true"

Explanation: After removing all non-alphanumeric characters, the string becomes empty. An empty string is considered a palindrome.

Constraints

- "1 <= s.length <= 2 * 10^5"
- "s" consists of printable ASCII characters.

Approach 1: Brute Force – Clean and Reverse

1. Initialize an empty string called "cleaned".
2. Traverse the original string character by character.
3. Check whether the current character is a letter or digit using "Character.isLetterOrDigit()".
4. If it is alphanumeric, convert it to lowercase using "Character.toLowerCase()" and append it to "cleaned".
5. Initialize another empty string called "reversed".
6. Traverse the cleaned string from the last index to the first index.
7. Append each character to "reversed".
8. Compare "reversed" with "cleaned" using "equals()".
9. If both strings are equal, return "true"; otherwise, return "false".

Complexity Analysis

- Time Complexity: "O(n²)" because repeated string concatenation inside loops creates new strings.
- Space Complexity: "O(n)" because additional strings are created to store the cleaned and reversed strings.

Approach 2: Optimal – Two Pointers

1. Initialize "left = 0" to point to the first character.
2. Initialize "right = s.length() - 1" to point to the last character.
3. Continue while "left < right".
4. If the left character is not alphanumeric, move "left" forward.
5. Otherwise, if the right character is not alphanumeric, move "right" backward.
6. If both characters are alphanumeric:
   - Convert both characters to lowercase.
   - Compare them.
   - If they are different, return "false".
   - Otherwise, move "left" forward and "right" backward.
7. If all valid character pairs match, return "true".

Complexity Analysis

- Time Complexity: "O(n)" because the two pointers traverse the string from opposite directions.
- Space Complexity: "O(1)" because no additional strings or data structures are created.

Key Takeaway

The brute-force approach creates cleaned and reversed strings to check for a palindrome.

The optimal approach uses two pointers to compare characters directly without creating additional strings, achieving linear time complexity and constant extra space.
