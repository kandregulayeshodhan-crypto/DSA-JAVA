121. Best Time to Buy and Sell Stock

Difficulty: Easy

LeetCode Link: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/

Problem Statement

You are given an array "prices" where "prices[i]" represents the price of a given stock on the ith day.

You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.

Return the maximum profit you can achieve from this transaction.

If you cannot achieve any profit, return "0".

Examples

Example 1

Input:

"prices = [7,1,5,3,6,4]"

Output:

"5"

Explanation: Buy on day 2 at price 1 and sell on day 5 at price 6.

Profit = 6 - 1 = 5.

Example 2

Input:

"prices = [7,6,4,3,1]"

Output:

"0"

Explanation: The stock prices keep decreasing, so no profitable transaction is possible.

Constraints

- "1 <= prices.length <= 10^5"
- "0 <= prices[i] <= 10^4"

Approach 1: Brute Force – Using Nested Loops

1. Initialize "maxProfit = 0" to store the maximum profit.
2. Use the outer loop ("i") to select every possible buying day.
3. Use the inner loop ("j") to select every possible selling day.
4. Start "j" from "i + 1" because selling must happen after buying.
5. Calculate the profit by subtracting the buying price from the selling price.
6. If the current profit is greater than "maxProfit", update "maxProfit".
7. Continue checking all possible buying and selling combinations.
8. Return "maxProfit".

Complexity Analysis

- Time Complexity: "O(n²)" because nested loops check every possible buying and selling pair.
- Space Complexity: "O(1)" because only a fixed number of variables are used.

Approach 2: Optimal – Single Pass

1. Initialize "minPrice = prices[0]" to store the minimum stock price seen so far.
2. Initialize "maxProfit = 0" to store the maximum profit.
3. Traverse the array using a single loop.
4. Calculate the current profit by subtracting "minPrice" from the current stock price.
5. Update "maxProfit" if the current profit is greater than the previous maximum profit.
6. Update "minPrice" if the current stock price is smaller than the minimum price seen so far.
7. Continue until the end of the array.
8. Return "maxProfit".

Complexity Analysis

- Time Complexity: "O(n)" because we traverse the array only once.
- Space Complexity: "O(1)" because we use only two variables for tracking the minimum price and maximum profit.

Key Takeaway: Instead of checking every possible buying and selling pair, maintain the minimum price seen so far and calculate the profit at each day. Always calculate the profit before updating the minimum price because buying must happen before selling.
