860. Lemonade Change

Difficulty: Easy
LeetCode: "860. Lemonade Change" (https://leetcode.com/problems/lemonade-change/)

Problem Statement

At a lemonade stand, each lemonade costs $5.

Customers are standing in a queue and buy one lemonade at a time. Each customer pays with either a "$5", "$10", or "$20" bill.

You must provide the correct change to each customer. Initially, you have no money.

Return "true" if you can provide the correct change to every customer; otherwise, return "false".

Examples

Example 1:

- Input: "bills = [5, 5, 5, 10, 20]"
- Output: "true"
- Explanation:
  - First three customers pay with $5 bills. No change is needed.
  - Fourth customer pays with $10. Give back one $5.
  - Fifth customer pays with $20. Give back one $10 and one $5.

Example 2:

- Input: "bills = [5, 5, 10, 10, 20]"
- Output: "false"
- Explanation:
  - After serving the first four customers, we have two $10 bills and no $5 bills.
  - The last customer pays with $20, but we cannot provide $15 change.

Example 3:

- Input: "bills = [10, 10]"
- Output: "false"
- Explanation: The first customer pays with $10, but we do not have a $5 bill to return.

Constraints

- "1 <= bills.length <= 10⁵"
- "bills[i]" is either "5", "10", or "20".

---

Approach: Greedy – Track $5 and $10 Bills

Intuition

Each lemonade costs $5, so:

- If a customer pays $5, no change is needed.
- If a customer pays $10, we must return one $5 bill.
- If a customer pays $20, we must return $15 change.

We only need to track the number of "$5" and "$10" bills because we never need to give a "$20" bill as change.

Important greedy decision:

When a customer pays $20, we have two possible ways to give $15 change:

1. One "$10" bill + one "$5" bill.
2. Three "$5" bills.

Prefer the first option because it saves smaller "$5" bills for future customers.

Algorithm

1. Initialize "five = 0" and "ten = 0".
2. Traverse the bills array:
   - If the customer pays $5: Increase "five".
   - If the customer pays $10:
     - If at least one "$5" is available, give it as change.
     - Decrease "five" and increase "ten".
     - Otherwise, return "false".
   - If the customer pays $20:
     - First, check whether one "$10" and one "$5" are available.
     - If yes, give them and decrease both counts.
     - Otherwise, check whether at least three "$5" bills are available.
     - If yes, give three "$5" bills.
     - Otherwise, return "false".
3. If all customers are served successfully, return "true".

Complexity Analysis

- Time Complexity: "O(n)" – We traverse the bills array exactly once.
- Space Complexity: "O(1)" – We use only two variables to track the available bills.

Key Takeaway

This problem uses a Greedy approach.

When multiple valid choices are available, choose the one that preserves the most useful resources for future customers.

Here, giving one "$10" and one "$5" for a "$20" bill is preferred over giving three "$5" bills because smaller bills are more useful for serving future customers.