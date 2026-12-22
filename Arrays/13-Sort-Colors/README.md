Sort Colors

Platform: LeetCode
Problem ID: 75
Difficulty: Medium
Problem Link: https://leetcode.com/problems/sort-colors/

Problem Statement

Given an array "nums" containing "n" objects colored red, white, or blue, sort them in-place so that objects of the same color are adjacent, with the colors in the order red, white, and blue.

We use the integers "0", "1", and "2" to represent red, white, and blue respectively.

You must solve this problem without using the library's sort function.

Examples

Example 1

Input: "nums = [2,0,2,1,1,0]"

Output: "[0,0,1,1,2,2]"

Explanation: All 0s come first, followed by 1s and then 2s.

Example 2

Input: "nums = [2,0,1]"

Output: "[0,1,2]"

Constraints

- "n == nums.length"
- "1 <= n <= 300"
- "nums[i]" is either "0", "1", or "2".

---

Approach 1: Brute Force — Selection Sort

Logic

Traverse the array using an outer loop from index 0 to n-2.

Assume the current index i contains the minimum element by setting minIndex = i.

Use an inner loop from i+1 to n-1 to find the smallest element in the remaining unsorted portion.

If a smaller element is found, update minIndex.

Swap arr[i] with arr[minIndex].
Repeat until the entire array is sorted.
All 0s come first, followed by 1s and then 2s.

Complexity Analysis

Time Complexity: O(n²) — nested loops traverse the remaining unsorted elements.

Auxiliary Space: O(1) — sorting is performed in-place using a temporary variable.

---

Approach 2: Better — Counting Frequencies

Logic

1. Initialize three variables: "count0", "count1", and "count2".
2. Traverse the array and count the occurrences of 0, 1, and 2.
3. Initialize an index variable to "0".
4. Overwrite the array with all 0s based on "count0".
5. Place all 1s based on "count1".
6. Place all 2s based on "count2".
7. The array is now sorted.

Complexity Analysis

- Time Complexity: "O(n)" — two traversals of the array are required.
- Auxiliary Space: "O(1)" — only three counting variables and an index are used.

---

Approach 3: Optimal — Dutch National Flag Algorithm

Logic

1. Initialize three pointers:
   - "low = 0"
   - "mid = 0"
   - "high = n - 1"
2. Traverse the array while "mid <= high".
3. If "nums[mid] == 0", swap "nums[low]" and "nums[mid]", then increment both "low" and "mid".
4. If "nums[mid] == 1", increment "mid".
5. If "nums[mid] == 2", swap "nums[mid]" and "nums[high]", then decrement "high".
6. Continue until "mid" crosses "high".
7. The array is sorted in-place.

Complexity Analysis

- Time Complexity: "O(n)" — each element is processed in a single traversal.
- Auxiliary Space: "O(1)" — sorting is performed in-place using three pointers.

---

Key Concept

- Brute Force: Use an sorting algorithm to arrange the elements.
- Better Approach: Count the occurrences of 0, 1, and 2, then overwrite the array.
- Optimal Approach: Use three pointers with the Dutch National Flag Algorithm.
- Three Pointers: "low", "mid", and "high" divide the array into three sections.

Remember:

- Brute Force uses sorting algorithm.
- Better Approach uses frequency counting.
- Optimal Approach uses three pointers to sort the array in a single pass.

The main goal is to improve from O(n²) time using Selection Sort to O(n) time with O(1) auxiliary space using the Dutch National Flag Algorithm.