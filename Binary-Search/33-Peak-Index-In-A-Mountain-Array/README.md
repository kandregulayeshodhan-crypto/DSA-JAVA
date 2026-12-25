852. Peak Index in a Mountain Array

Difficulty: Medium

LeetCode Link: https://leetcode.com/problems/peak-index-in-a-mountain-array/

Problem Statement

Given a mountain array "arr", return the index of the peak element.

A mountain array first increases and then decreases. The peak is the element greater than both its neighbours.

Example

Input:

arr = [0, 2, 5, 3, 1]

Output:

2

Explanation:

The peak element is "5", and its index is "2".

Constraints

- "3 <= arr.length <= 10⁵"
- "0 <= arr[i] <= 10⁶"
- The array is guaranteed to be a mountain array.

Approach 1: Brute Force – Linear Search

Intuition

We need to find the element that is greater than both its previous and next elements.

We traverse the array and check each middle element.

Steps

1. Traverse the array from index "1" to "n-2".
2. Check whether the current element is greater than both its neighbours.
3. If the condition is true, return the current index.
4. If no peak is found, return "-1".

Code

class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int n = arr.length;

        for (int i = 1; i < n - 1; i++) {
            if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {
                return i;
            }
        }

        return -1;
    }
}

Complexity Analysis

- Time Complexity: "O(n)" – We traverse the array in the worst case.
- Auxiliary Space: "O(1)" – No extra data structure is used.

Approach 2: Optimal – Binary Search

Intuition

A mountain array has two parts:

- Increasing slope: Elements are increasing, so the peak is on the right.
- Decreasing slope: Elements are decreasing, so the peak is on the left.

We use binary search to find where the increasing slope changes into a decreasing slope.

Steps

1. Initialize "low = 1" and "high = n-2" because the peak cannot be at either end.
2. Calculate the middle index.
3. If "arr[mid]" is greater than both neighbours, return "mid".
4. If "arr[mid] < arr[mid+1]", we are on the increasing slope. Move right using "low = mid + 1".
5. Otherwise, we are on the decreasing slope. Move left using "high = mid - 1".
6. Continue until the peak is found.

Code

class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int n = arr.length;

        int low = 1;
        int high = n - 2;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] > arr[mid - 1] &&
                arr[mid] > arr[mid + 1]) {
                return mid;
            }
            else if (arr[mid] < arr[mid + 1]) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        return -1;
    }
}

Complexity Analysis

- Time Complexity: "O(log n)" – Binary search reduces the search space by half in every iteration.
- Auxiliary Space: "O(1)" – Only a few variables are used.

Key Takeaway

Pattern: Binary Search on a Mountain Array

- Increasing slope → Move right.
- Decreasing slope → Move left.
- Peak → Current element is greater than both neighbours.

Binary search finds the peak in "O(log n)" time.