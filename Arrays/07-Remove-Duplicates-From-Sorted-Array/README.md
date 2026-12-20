26. Remove Duplicates from Sorted Array

Difficulty: Easy

LeetCode Link: https://leetcode.com/problems/remove-duplicates-from-sorted-array/

Problem Statement

Given an integer array "nums" sorted in non-decreasing order, remove the duplicates in-place so that each unique element appears only once.

The relative order of the elements should be kept the same.

Return the number of unique elements in "nums".

The first "k" elements of "nums" should contain the unique elements, where "k" is the number of unique elements.

Examples

Example 1

Input:

"nums = [1,1,2]"

Output:

"2"

Explanation: The first two elements of the array become "[1,2]".

Example 2

Input:

"nums = [0,0,1,1,1,2,2,3,3,4]"

Output:

"5"

Explanation: The first five elements of the array become "[0,1,2,3,4]".

Constraints

- "1 <= nums.length <= 3 * 10^4"
- "-100 <= nums[i] <= 100"
- "nums" is sorted in non-decreasing order.

Approach 1: Brute Force – Using ArrayList

1. Create an empty ArrayList called "temp" to store unique elements.
2. Traverse the given array using a loop.
3. Check whether the ArrayList is empty or the current element is different from its last element.
4. If either condition is true, add the current element to the ArrayList.
5. After traversal, copy all unique elements from the ArrayList back into the original array.
6. Return the size of the ArrayList.

Complexity Analysis

- Time Complexity: "O(n)" because we traverse the array once and each ArrayList operation used here takes O(1) time.
- Space Complexity: "O(n)" because the ArrayList stores the unique elements.

Approach 2: Optimal – Two Pointers

1. Initialize "i = 0" to track the position of the last unique element.
2. Start another pointer "j = 1" to traverse the array.
3. Compare "nums[i]" with "nums[j]".
4. If both elements are equal, move "j" forward because it is a duplicate.
5. If both elements are different:
   - Increment "i" to find the next position for a unique element.
   - Copy "nums[j]" into "nums[i]".
6. Continue until "j" reaches the end of the array.
7. Return "i + 1" because the index starts from 0, while the number of unique elements starts from 1.

Complexity Analysis

- Time Complexity: "O(n)" because the "j" pointer traverses the array once.
- Space Complexity: "O(1)" because we modify the original array without using any additional data structure.

Final Comparison

Approach| Time Complexity| Space Complexity
Brute Force (ArrayList)| O(n)| O(n)
Optimal (Two Pointers)| O(n)| O(1)

Key Takeaway: Since the array is already sorted, duplicate elements appear next to each other. We can use two pointers to identify unique elements and modify the original array in-place without using extra space.
