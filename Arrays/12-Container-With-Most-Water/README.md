Container With Most Water

Platform: LeetCode
Problem ID: 11
Difficulty: Medium
Problem Link: https://leetcode.com/problems/container-with-most-water/

Problem Statement

You are given an integer array "height" of length "n".

There are "n" vertical lines drawn such that the two endpoints of the ith line are "(i, 0)" and "(i, height[i])".

Find two lines that together with the x-axis form a container that holds the most water.

Return the maximum amount of water a container can store.

Examples

Example 1

Input: "height = [1,8,6,2,5,4,8,3,7]"

Output: "49"

Explanation: The vertical lines at indices "1" and "8" form a container with width "7" and minimum height "7".

Area = "7 × 7 = 49".

Example 2

Input: "height = [1,1]"

Output: "1"

Explanation: The width is "1" and the minimum height is "1".

Area = "1 × 1 = 1".

Constraints

- "n == height.length"
- "2 <= n <= 10^5"
- "0 <= height[i] <= 10^4"

---

Approach 1: Brute Force

Logic

1. Initialize "maxWater = 0".

2. Use two nested loops to check every possible pair of vertical lines.

3. Calculate the width using "j - i".

4. Find the minimum height between the two lines using "min(height[i], height[j])".

5. Calculate the water stored using the formula:
   
   "Area = Width × Minimum Height"

6. Update "maxWater" whenever a larger area is found.

7. Return the maximum area.

Complexity Analysis

- Time Complexity: "O(n²)" — two nested loops check every possible pair of lines.
- Auxiliary Space: "O(1)" — only a few variables are used.

---

Approach 2: Optimal — Two Pointers

Logic

1. Initialize two pointers: "left = 0" and "right = n - 1".

2. Initialize "maxWater = 0".

3. Calculate the width between the two pointers using "right - left".

4. Find the minimum height between the two lines.

5. Calculate the area using:
   
   "Area = (right - left) × min(height[left], height[right])"

6. Update the maximum area.

7. If the left line is shorter, move the left pointer one step right.

8. Otherwise, move the right pointer one step left.

9. Repeat until both pointers meet.

10. Return the maximum area.

Complexity Analysis

- Time Complexity: "O(n)" — each pointer moves towards the other at most "n - 1" times.
- Auxiliary Space: "O(1)" — only two pointers and a few variables are used.

---

Key Concept

- Brute Force: Check every possible pair of lines and calculate the water area.
- Two Pointers: Start with the widest container and move the pointer with the smaller height.
- Area Formula: "Width × Minimum Height".
- Important Observation: The shorter line limits the amount of water a container can hold.

Remember: Brute force checks all possible pairs in "O(n²)" time, whereas the Two Pointers approach eliminates unnecessary comparisons and solves the problem in "O(n)" time.

The key intuition is to move the shorter line because moving the taller line cannot increase the limiting height and will only reduce the width.
