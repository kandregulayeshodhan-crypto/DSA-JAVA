344. Reverse String

Difficulty: Easy

LeetCode Link: https://leetcode.com/problems/reverse-string/

Problem Statement

Write a function that reverses a string.

The input string is given as an array of characters "s".

You must reverse the string in-place with O(1) extra memory.

Examples

Example 1:

- Input: "s = ["h","e","l","l","o"]"
- Output: "["o","l","l","e","h"]"
- Explanation: The characters are reversed in-place.

Example 2:

- Input: "s = ["H","a","n","n","a","h"]"
- Output: "["h","a","n","n","a","H"]"
- Explanation: The characters are reversed from both ends towards the center.

Constraints

- "1 <= s.length <= 10^5"
- "s[i]" is a printable ASCII character.

---

Approach 1: Optimal – Two Pointers (Swapping)

Intuition

We need to reverse the character array in-place.

Instead of creating another array, think about reversing the array from both ends.

Use two pointers:

- "left" – Starts at the first character.
- "right" – Starts at the last character.

Swap the characters at these two positions.

After swapping, move "left" one step forward and "right" one step backward.

Continue until both pointers meet or cross each other.

Steps

1. Initialize "left = 0".
2. Initialize "right = s.length - 1".
3. Run a while loop as long as "left < right".
4. Store "s[left]" in a temporary variable.
5. Assign "s[right]" to "s[left]".
6. Assign the temporary variable to "s[right]".
7. Increment "left" and decrement "right".
8. Stop when "left >= right".

Complexity Analysis

- Time Complexity: O(n) – Each character is visited at most once during the swapping process.
- Space Complexity: O(1) – Only one temporary variable and two pointers are used. No additional array is created.

---

Key Takeaway

- Use two pointers starting from opposite ends of the array.
- Swap the characters and move both pointers towards the center.
- The condition "left < right" prevents unnecessary swaps.
- Reversing can be done in-place without using extra memory.

Pattern: Strings + Two Pointers + In-place Swapping