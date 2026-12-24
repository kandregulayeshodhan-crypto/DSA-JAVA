3731. Find Missing Elements

Difficulty: Easy
LeetCode: "3731. Find Missing Elements" (https://leetcode.com/problems/find-missing-elements/)

Problem Statement

You are given an integer array "nums".

Return a list containing all the integers that are missing between the minimum and maximum elements of the array.

The result should be in ascending order.

In simple words:

- Find the minimum and maximum elements.
- Check all numbers between them.
- Return the numbers that are not present in the array.

Examples

Example 1:

- Input: "nums = [1,4,2,5]"
- Output: "[3]"
- Explanation: The minimum is 1 and the maximum is 5. Only 3 is missing.

Example 2:

- Input: "nums = [7,8,6,9]"
- Output: "[]"
- Explanation: No numbers are missing between 6 and 9.

Constraints

- "1 <= nums.length <= 100"
- "1 <= nums[i] <= 100"

---

Approach 1: Brute Force – Linear Search

Intuition

First, find the minimum and maximum elements in the array.

Then check every number between them.

For each number, search the original array to determine whether it exists.

- If the number exists, skip it.
- If the number does not exist, add it to the result list.

Algorithm

1. Initialize "min" and "max" with the first array element.
2. Traverse the array to find the minimum and maximum values.
3. Create an empty result list.
4. Run a loop from "min" to "max".
5. For each number, search the entire array using another loop.
6. If the number is not found, add it to the result list.
7. Return the result list.

Complexity Analysis

Let:

- "n" = number of elements in the array.

- "R" = range between minimum and maximum.

- Time Complexity: "O(n × R)" – For every number in the range, we may search all "n" elements.

- Space Complexity: "O(k)" – The result list stores "k" missing elements.

---

Approach 2: Optimal – HashSet

Intuition

In the brute force approach, we search the entire array for every number.

We can avoid repeated searching by using a "HashSet".

A HashSet stores unique elements and provides average "O(1)" lookup time.

First, store all array elements in the HashSet while finding the minimum and maximum values.

Then check every number between "min" and "max".

- If the HashSet contains the number, it is present.
- If the HashSet does not contain the number, it is missing.

Add all missing numbers to the result list.

Algorithm

1. Initialize "min" and "max" with the first array element.
2. Create a HashSet.
3. Traverse the array:
   - Update the minimum and maximum values.
   - Add every element to the HashSet.
4. Create an empty result list.
5. Run a loop from "min" to "max".
6. Check whether each number exists using "set.contains(i)".
7. If it does not exist, add it to the result list.
8. Return the result list.

Complexity Analysis

Let:

- "n" = number of elements in the array.

- "R" = range between minimum and maximum.

- Time Complexity: "O(n + R)" average – We traverse the array once to build the HashSet and then check each number in the range.

- Space Complexity: "O(n + k)" – The HashSet stores up to "n" elements, and the result list stores "k" missing elements.

Key Takeaway

This problem uses Arrays + Hashing + Range Traversal.

The main optimization is replacing repeated linear searches with HashSet lookups.

Remember:

- Brute Force: Check every number by searching the original array.
- HashSet: Store the elements and check their existence efficiently.

HashSet helps reduce the time complexity from "O(n × R)" to average "O(n + R)".