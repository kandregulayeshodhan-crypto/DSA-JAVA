724. Find Pivot Index

Difficulty: Easy

LeetCode Link: https://leetcode.com/problems/find-pivot-index/

Problem Statement

Given an array of integers "nums", calculate the pivot index of this array.

The pivot index is the index where the sum of all the numbers strictly to the left of the index is equal to the sum of all the numbers strictly to the right of the index.

If the index is at the beginning of the array, the left sum is 0.

If the index is at the end of the array, the right sum is 0.

Return the leftmost pivot index. If no such index exists, return "-1".

Examples

Example 1:

- Input: "nums = [1,7,3,6,5,6]"
- Output: "3"
- Explanation: The pivot index is 3. The left sum is "1 + 7 + 3 = 11", and the right sum is "5 + 6 = 11".

Example 2:

- Input: "nums = [1,2,3]"
- Output: "-1"
- Explanation: No index has equal left and right sums.

Example 3:

- Input: "nums = [2,1,-1]"
- Output: "0"
- Explanation: The left sum is 0 because there are no elements to the left. The right sum is "1 + (-1) = 0".

Constraints

- "1 <= nums.length <= 10^4"
- "-1000 <= nums[i] <= 1000"

---

Approach 1: Brute Force – Calculate Left Sum and Right Sum

Intuition

We need to find an index where the sum of elements on the left side is equal to the sum of elements on the right side.

Instead of calculating both sums for the entire array at once, consider every index as a possible pivot.

For each index:

- Calculate the left sum by adding all elements before that index.
- Calculate the right sum by adding all elements after that index.
- If both sums are equal, return the current index.

If they are not equal, check the next index.

Steps

1. Use an outer loop to consider every index as a possible pivot.
2. Initialize "leftSum = 0" and "rightSum = 0".
3. Use an inner loop from "0" to "i - 1" to calculate the left sum.
4. Use another inner loop from "i + 1" to "nums.length - 1" to calculate the right sum.
5. Compare "leftSum" and "rightSum".
6. If both are equal, return the current index.
7. If no pivot index is found, return "-1".

Complexity Analysis

- Time Complexity: O(n²) – For every index, we traverse the left and right portions of the array to calculate their sums.
- Space Complexity: O(1) – We use only two sum variables.

---

Approach 2: Optimal – Total Sum + Running Left Sum

Intuition

In the brute force approach, we calculate the left sum and right sum separately for every index.

But think about this:

What if we calculate the total sum of the array only once?

The total sum contains all elements, including the current pivot element.

For any index "i":

[
TotalSum = LeftSum + nums[i] + RightSum
]

Rearranging the formula:

[
RightSum = TotalSum - LeftSum - nums[i]
]

Now we don't need to calculate the right sum by traversing the array again.

We can calculate it directly using the total sum and the current left sum.

Steps

1. Initialize "totalSum = 0".

2. Traverse the array once and calculate the total sum.

3. Initialize "leftSum = 0".

4. Traverse the array again.

5. Calculate the right sum using:
   
   "rightSum = totalSum - leftSum - nums[i]"

6. Check whether "leftSum == rightSum".

7. If both sums are equal, return the current index.

8. Otherwise, add the current element to "leftSum" before moving to the next index.

9. If no pivot index is found, return "-1".

Complexity Analysis

- Time Complexity: O(n) – We traverse the array twice: once to calculate the total sum and once to find the pivot index.
- Space Complexity: O(1) – We use only a few variables.

---

Key Takeaway

- Brute Force: For every index, independently calculate the left sum and right sum.
- Optimal: Calculate the total sum once and derive the right sum using the formula:

[
RightSum = TotalSum - LeftSum - CurrentElement
]

- Maintain a running left sum as you traverse the array.
- Always check the pivot condition before adding the current element to the left sum.
- The optimal approach reduces time complexity from O(n²) to O(n).

Pattern: Arrays + Prefix Sum + Running Sum