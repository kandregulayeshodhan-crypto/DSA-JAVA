268. Missing Number

Difficulty: Easy

LeetCode Link: https://leetcode.com/problems/missing-number/

Problem Statement

Given an array "nums" containing "n" distinct numbers in the range "[0, n]", return the only number in the range that is missing from the array.

Examples

Example 1:

- Input: "nums = [3,0,1]"
- Output: "2"
- Explanation: The numbers from "0" to "3" are "[0,1,2,3]". The number "2" is missing.

Example 2:

- Input: "nums = [0,1]"
- Output: "2"
- Explanation: The number "2" is missing from the range "[0,2]".

Example 3:

- Input: "nums = [9,6,4,2,3,5,7,0,1]"
- Output: "8"
- Explanation: The number "8" is missing from the range "[0,9]".

Constraints

- "n == nums.length"
- "1 <= n <= 10^4"
- "0 <= nums[i] <= n"
- All the numbers of "nums" are unique.

---

Approach 1: Brute Force – Linear Search

Intuition

The array contains "n" distinct numbers from the range "[0, n]", and one number is missing.

We can check every number from "0" to "n" and search whether it exists in the array.

If a number is not found, that is our missing number.

Steps

1. Use an outer loop to check every number from "0" to "n".
2. Initialize "found = false" for each number.
3. Use an inner loop to search for the current number in the array.
4. If the number is found, set "found = true" and break the inner loop.
5. If "found == false", return the current number.
6. If no missing number is found, return "-1".

Complexity Analysis

- Time Complexity: O(n²) – For every number from "0" to "n", we search the entire array.
- Space Complexity: O(1) – Only a boolean variable is used.

---

Approach 2: Better – HashSet

Intuition

In brute force, we repeatedly search the entire array for every expected number.

Instead, we can store all array elements in a HashSet.

A HashSet allows us to check whether a number exists in O(1) average time.

Steps

1. Create an empty HashSet.
2. Traverse the array and insert all elements into the HashSet.
3. Traverse the expected range from "0" to "n".
4. Check whether the current number exists using "contains()".
5. If the number does not exist, return it as the missing number.
6. If no missing number is found, return "-1".

Complexity Analysis

- Time Complexity: O(n) average – One traversal to insert elements and another traversal to find the missing number.
- Space Complexity: O(n) – The HashSet stores the array elements.

---

Approach 3: Optimal – Sum Formula

Intuition

Instead of searching for the missing number, think about the sum of all expected numbers.

The array should contain every number from "0" to "n".

We know the formula for the sum of the first "n" natural numbers:

[
ExpectedSum = \frac{n(n+1)}{2}
]

The actual array sum is the sum of all elements present in the array.

Therefore:

[
MissingNumber = ExpectedSum - OriginalSum
]

Steps

1. Find the array length "n".
2. Calculate the expected sum using "n * (n + 1) / 2".
3. Calculate the actual sum of all array elements.
4. Subtract the actual sum from the expected sum.
5. The difference is the missing number.

Complexity Analysis

- Time Complexity: O(n) – We traverse the array once to calculate its sum.
- Space Complexity: O(1) – Only a few variables are used.

Important: We use "long" for the sum calculations to avoid integer overflow.

---

Approach 4: Optimal – XOR

Intuition

XOR has an important property:

- "a ^ a = 0" – Same numbers cancel each other.
- "a ^ 0 = a" – XOR with zero leaves the number unchanged.

The array should contain all numbers from "0" to "n", except one missing number.

If we XOR all expected numbers and then XOR all array elements, the numbers that appear in both groups cancel each other.

Only the missing number remains.

Steps

1. Initialize "xor = 0".
2. Traverse from "0" to "n" and XOR every expected number with "xor".
3. Traverse the array and XOR every array element with "xor".
4. All matching numbers cancel each other.
5. The remaining XOR value is the missing number.
6. Return "xor".

Complexity Analysis

- Time Complexity: O(n) – We traverse the expected range and the array once each.
- Space Complexity: O(1) – Only one variable is used.

---

Key Takeaway

- Brute Force: Check every expected number using linear search.
- Better: Store elements in a HashSet for faster searching.
- Optimal (Sum Formula): Calculate the expected sum and subtract the actual sum.
- Optimal (XOR): Use XOR properties to cancel matching numbers and obtain the missing number.

Patterns: Arrays + Hashing + Mathematics + Bit Manipulation (XOR)