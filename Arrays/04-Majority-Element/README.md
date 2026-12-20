169. Majority Element

Difficulty: Easy

LeetCode Link: https://leetcode.com/problems/majority-element/

Problem Statement

Given an array "nums" of size "n", return the majority element.

The majority element is the element that appears more than "n / 2" times in the array.

You may assume that the majority element always exists in the array.

Examples

Example 1:

- Input: "nums = [3,2,3]"
- Output: "3"
- Explanation: The element "3" appears 2 times, which is more than "3 / 2 = 1".

Example 2:

- Input: "nums = [2,2,1,1,1,2,2]"
- Output: "2"
- Explanation: The element "2" appears 4 times, which is more than "7 / 2 = 3".

Constraints

- "n == nums.length"
- "1 <= n <= 5 * 10^4"
- "-10^9 <= nums[i] <= 10^9"
- The majority element always exists in the array.

---

Approach 1: Brute Force – Count Every Element

Intuition

For every element, count how many times it appears in the entire array.

If its count is greater than "n / 2", that element is the majority element.

Steps

1. Use the outer loop to select each element as a candidate.
2. Initialize "count = 0".
3. Use the inner loop to traverse the entire array.
4. Whenever "nums[i] == nums[j]", increment "count".
5. If "count > nums.length / 2", return "nums[i]".
6. If no element is found, return "-1".

Complexity Analysis

- Time Complexity: O(n²) – For every element, we traverse the entire array to count its occurrences.
- Space Complexity: O(1) – We use only a few variables.

---

Approach 2: Better – HashMap Frequency Counting

Intuition

Instead of repeatedly counting the same elements, store the frequency of each element in a HashMap.

Whenever we encounter an element, increase its frequency by 1.

As soon as its frequency becomes greater than "n / 2", we have found the majority element.

Steps

1. Create a HashMap to store each element and its frequency.
2. Traverse the array.
3. Use "getOrDefault()" to get the current frequency and increase it by 1.
4. Check whether the updated frequency is greater than "n / 2".
5. If yes, return that element.
6. Otherwise, continue traversing the array.

Complexity Analysis

- Time Complexity: O(n) average – We traverse the array once, and HashMap operations take O(1) average time.
- Space Complexity: O(n) – In the worst case, the HashMap stores multiple distinct elements.

---

Approach 3: Optimal – Boyer-Moore Voting Algorithm

Intuition

Think of every occurrence of a different element as cancelling one occurrence of the current candidate.

The majority element appears more than all other elements combined.

Therefore, even after cancelling different elements against it, the majority element will remain as the final candidate.

Steps

1. Initialize "candidate = 0" and "count = 0".
2. Traverse the array.
3. If "count == 0", select the current element as the new candidate.
4. If the current element equals the candidate, increment "count".
5. Otherwise, decrement "count".
6. After traversing the array, return the candidate.

Why Does It Work?

- When the current element matches the candidate, it supports the candidate by increasing the count.
- When it differs, it cancels one occurrence of the candidate by decreasing the count.
- Since the majority element appears more than "n / 2" times, it cannot be completely cancelled by all other elements.
- Therefore, the final candidate is guaranteed to be the majority element.

Complexity Analysis

- Time Complexity: O(n) – We traverse the array only once.
- Space Complexity: O(1) – We use only two variables, "candidate" and "count".

---

Key Takeaway

- Brute Force: Count the occurrences of every element using nested loops.
- Better: Use a HashMap to store element frequencies.
- Optimal: Use Boyer-Moore Voting Algorithm to find the majority element in one traversal with constant extra space.

Pattern: Array + Hashing + Greedy (Boyer-Moore Voting)
