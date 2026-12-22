283. Move Zeroes

Difficulty: Easy

LeetCode Link: https://leetcode.com/problems/move-zeroes/

Problem Statement

Given an integer array "nums", move all "0"s to the end of it while maintaining the relative order of the non-zero elements.

You must do this in-place without making a copy of the array.

Examples

Example 1:

- Input: "nums = [0,1,0,3,12]"
- Output: "[1,3,12,0,0]"
- Explanation: All non-zero elements are moved to the beginning while maintaining their original order. Zeros are moved to the end.

Example 2:

- Input: "nums = [0]"
- Output: "[0]"
- Explanation: The array contains only one zero, so no changes are needed.

Constraints

- "1 <= nums.length <= 10^4"
- "-2^31 <= nums[i] <= 2^31 - 1"

---

Approach 1: Brute Force – Temporary Array

Intuition

First, collect all non-zero elements into a temporary array.

After collecting them, copy those elements back into the original array.

Finally, fill all the remaining positions with zeros.

This maintains the relative order of non-zero elements.

Steps

1. Create a temporary array of the same size as the original array.
2. Initialize "index = 0" to track the next available position in the temporary array.
3. Traverse the original array.
4. Whenever a non-zero element is found, store it in "temp[index]" and increment "index".
5. Copy all collected non-zero elements back into the original array.
6. Fill the remaining positions with zeros.

Complexity Analysis

- Time Complexity: O(n) – We traverse the array three times.
- Space Complexity: O(n) – We use an additional temporary array.

---

Approach 2: Optimal – Two Pointers (Swapping)

Intuition

Instead of creating another array, we can rearrange elements directly in the original array using two pointers.

Think of the two pointers as having different responsibilities:

- "i" – Traverses the entire array and searches for non-zero elements.
- "j" – Tracks the position where the next non-zero element should be placed.

Whenever "i" finds a non-zero element:

1. Swap "nums[i]" with "nums[j]".
2. Increment "j" because the next non-zero element should be placed at the next position.

This moves all non-zero elements to the beginning and zeros to the end.

Steps

1. Initialize "j = 0".
2. Traverse the array using pointer "i".
3. If "nums[i] != 0", swap "nums[i]" with "nums[j]".
4. Increment "j" to move to the next position for a non-zero element.
5. Continue until the entire array is traversed.
6. All non-zero elements will be at the beginning, followed by zeros.

Complexity Analysis

- Time Complexity: O(n) – We traverse the array only once.
- Space Complexity: O(1) – We rearrange elements in the original array without using an additional array.

---

Key Takeaway

- Brute Force: Use a temporary array to collect non-zero elements and fill the remaining positions with zeros.
- Optimal: Use two pointers and swapping to rearrange elements in-place.
- The two-pointer approach reduces extra space from O(n) to O(1).

Pattern: Arrays + Two Pointers + In-place Swapping