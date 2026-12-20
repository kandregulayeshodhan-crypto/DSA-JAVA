217. Contains Duplicate

Difficulty: Easy

LeetCode Link: https://leetcode.com/problems/contains-duplicate/

Problem Statement

Given an integer array "nums", return "true" if any value appears at least twice in the array.

Return "false" if every element is distinct.

Examples

Example 1:

- Input: "nums = [1,2,3,1]"
- Output: "true"
- Explanation: The element "1" appears twice.

Example 2:

- Input: "nums = [1,2,3,4]"
- Output: "false"
- Explanation: Every element appears only once.

Example 3:

- Input: "nums = [1,1,1,3,3,4,3,2,4,2]"
- Output: "true"
- Explanation: Multiple elements appear more than once.

Constraints

- "1 <= nums.length <= 10^5"
- "-10^9 <= nums[i] <= 10^9"

---

Approach 1: Brute Force – Nested Loops

Intuition

Compare every element with the elements that come after it.

If any two elements are equal, we have found a duplicate, so return "true".

If all comparisons finish without finding a duplicate, return "false".

Steps

1. Use the outer loop to select each element.
2. Start the inner loop from "i + 1" to check only the elements after the current element.
3. Compare "nums[i]" with "nums[j]".
4. If both elements are equal, return "true".
5. If no duplicate is found after checking all pairs, return "false".

Complexity Analysis

- Time Complexity: O(n²) – Nested loops compare pairs of elements in the array.
- Space Complexity: O(1) – No extra data structure is used.

---

Approach 2: Optimal – HashSet

Intuition

Instead of comparing every element with every other element, use a HashSet to remember the elements we have already visited.

Before adding an element to the HashSet, check whether it already exists.

- If the element already exists, it is a duplicate. Return "true".
- If it does not exist, add it to the HashSet.

Steps

1. Create an empty HashSet.
2. Traverse the array using a loop.
3. Check whether the current element already exists in the HashSet using "contains()".
4. If it exists, return "true".
5. Otherwise, add the current element to the HashSet using "add()".
6. If the loop finishes without finding a duplicate, return "false".

Complexity Analysis

- Time Complexity: O(n) average – We traverse the array once. HashSet lookup and insertion take O(1) average time.
- Space Complexity: O(n) – In the worst case, the HashSet stores all elements.

---

Key Takeaway

- Brute Force: Use nested loops to compare every pair of elements.
- Better: Use a HashSet to check whether an element has already appeared.
- HashSet reduces the average time complexity from O(n²) to O(n).

Pattern: Arrays + Hashing (HashSet)
