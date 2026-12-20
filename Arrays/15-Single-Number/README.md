136. Single Number

Difficulty: Easy

LeetCode Link: https://leetcode.com/problems/single-number/

Problem Statement

Given a non-empty array of integers "nums", every element appears twice except for one element that appears exactly once.

Find the element that appears only once.

You must implement a solution with linear runtime complexity and use only constant extra space.

Examples

Example 1

Input:

"nums = [2,2,1]"

Output:

"1"

Explanation: 2 appears twice, while 1 appears only once.

Example 2

Input:

"nums = [4,1,2,1,2]"

Output:

"4"

Explanation: 1 and 2 appear twice, while 4 appears only once.

Example 3

Input:

"nums = [1]"

Output:

"1"

Explanation: The only element appears once.

Constraints

- "1 <= nums.length <= 3 * 10^4"
- "-3 * 10^4 <= nums[i] <= 3 * 10^4"
- Each element in the array appears twice except for one element, which appears once.

Approach 1: Brute Force – Nested Loops

1. Traverse the array using the outer loop.
2. Initialize "count = 0" for every element.
3. Use an inner loop to compare the current element with every element in the array.
4. If both elements are equal, increment "count".
5. After checking the entire array, verify whether "count == 1".
6. If the count is 1, return the current element.
7. Repeat until the single element is found.

Complexity Analysis

- Time Complexity: "O(n²)" because nested loops check the occurrences of every element.
- Space Complexity: "O(1)" because only a fixed number of variables are used.

Approach 2: Better – Using HashMap

1. Create a "HashMap<Integer, Integer>" to store each element and its frequency.
2. Traverse the array.
3. For every element, update its frequency using "getOrDefault()".
4. After counting all elements, traverse the array again.
5. Check the frequency of each element using "map.get()".
6. If its frequency is 1, return that element.

Complexity Analysis

- Time Complexity: "O(n)" because we traverse the array twice, and HashMap operations take O(1) average time.
- Space Complexity: "O(n)" because the HashMap stores the frequency of distinct elements.

Approach 3: Optimal – Using XOR

1. Initialize "xor = 0".
2. Traverse the array using a loop.
3. Perform the XOR operation between "xor" and the current element.
4. Store the result back in "xor".
5. Continue until all elements are processed.
6. Return "xor".

XOR Properties

- "a ^ a = 0" – XOR of two identical numbers is zero.
- "a ^ 0 = a" – XOR of a number with zero gives the same number.
- XOR is commutative and associative, so the order of operations does not matter.

Complexity Analysis

- Time Complexity: "O(n)" because we traverse the array only once.
- Space Complexity: "O(1)" because only one extra variable is used.

Key Takeaway

- Brute Force: Use nested loops to count the occurrences of each element.
- Better: Use a HashMap to store the frequency of each element.
- Optimal: Use XOR because duplicate elements cancel each other out, leaving only the single element.

The XOR approach achieves O(n) time complexity and O(1) extra space.
