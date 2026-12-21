392. Is Subsequence

Difficulty: Easy

LeetCode Link: https://leetcode.com/problems/is-subsequence/

Problem Statement

Given two strings "s" and "t", return "true" if "s" is a subsequence of "t", or "false" otherwise.

A subsequence of a string is a new string formed from the original string by deleting some (or no) characters without changing the relative order of the remaining characters.

Examples

Example 1:

- Input: "s = "abc", t = "ahbgdc""
- Output: "true"
- Explanation: The characters "a", "b", and "c" appear in "t" in the same order.

Example 2:

- Input: "s = "axc", t = "ahbgdc""
- Output: "false"
- Explanation: Although "a" and "c" appear in "t", the character "x" is missing.

Constraints

- "0 <= s.length <= 100"
- "0 <= t.length <= 10^4"
- Both strings consist only of lowercase English letters.

---

Approach 1: Optimal – Two Pointers

Intuition

We need to check whether all characters of "s" appear in "t" in the same relative order.

Instead of generating different subsequences, we can use two pointers to traverse both strings.

Think of the pointers as having different responsibilities:

- "i" – Tracks the current character we need to find in "s".
- "j" – Traverses string "t" to search for that character.

Whenever both characters match, we found the required character, so move "i" forward.

Whether the characters match or not, move "j" forward because we must continue searching through "t".

If "i" reaches the end of "s", all characters have been matched in the correct order.

Steps

1. Initialize "i = 0" to point to the first character of "s".
2. Initialize "j = 0" to point to the first character of "t".
3. Run a while loop while "i < s.length()" and "j < t.length()".
4. Compare "s.charAt(i)" with "t.charAt(j)".
5. If both characters match, increment "i".
6. Increment "j" in every iteration to continue traversing "t".
7. After the loop, check whether "i == s.length()".
8. If yes, return "true"; otherwise, return "false".

Complexity Analysis

- Time Complexity: O(n) – We traverse string "t" at most once, where "n" is the length of "t".
- Space Complexity: O(1) – We use only two pointer variables.

---

Key Takeaway

- A subsequence maintains the relative order of characters but does not require them to be adjacent.
- Use two pointers to check whether all characters of "s" can be matched in "t".
- Move the first pointer only when characters match.
- Always move the second pointer to continue searching.
- If the first pointer reaches the end of "s", it is a valid subsequence.

Pattern: Strings + Two Pointers