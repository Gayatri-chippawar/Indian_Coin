# 🪙Indian Coin Change using Greedy Algorithm (Java)
## 📍Overview

This program implements the Greedy Algorithm to solve the Indian Coin Change Problem.
The goal is to determine the minimum number of coins/notes required to make a given amount using available Indian currency denominations.

The algorithm always selects the largest possible denomination first, reducing the remaining amount until it becomes zero.

## ✒️Problem Statement

Given:

A set of Indian currency denominations

A target amount

Find the minimum number of coins/notes required to make that amount.

Example:

Amount = 1590
Coins = {1,2,5,10,20,50,100,500,2000}
Greedy Strategy

Sort the coin denominations in descending order.

Pick the largest coin that is less than or equal to the remaining amount.

Subtract the coin value from the amount.

Repeat the process until the amount becomes 0.

This works for the Indian currency system because it follows a canonical coin system where the greedy choice always leads to the optimal solution.

## 📃Code Explanation
1. Coin Array
Integer[] coins = {1,2,5,10,20,50,100,500,2000};

Contains all available Indian currency denominations.

2. Sorting Coins in Descending Order
Arrays.sort(coins, Comparator.reverseOrder());

Coins are sorted from largest to smallest so the algorithm can choose the largest denomination first.

Result:

{2000, 500, 100, 50, 20, 10, 5, 2, 1}
3. Variables Used
int amt = 1590;
int cnt = 0;
ArrayList<Integer> ans = new ArrayList<>();

amt → Target amount

cnt → Number of coins/notes used

ans → Stores the coins/notes selected

## 🪜 Steps:

Traverse all coin denominations.

If the coin value is less than or equal to the remaining amount, use it.

Continue using the same coin until it cannot be used anymore.

Move to the next smaller coin.

5. Output
System.out.println("Number of notes required : "+cnt+" ans Coins used are "+ans);

Example Output:

Number of notes required : 7 ans Coins used are [500, 500, 500, 50, 20, 20]
Time Complexity
Operation	Complexity
Sorting coins	O(n log n)
Greedy traversal	O(n)
Overall	O(n log n)

Where n = number of coin denominations.

Space Complexity
O(k)

Where k is the number of coins used (stored in the ArrayList).

## 🔑Key Concepts Used

Greedy Algorithm

Arrays

Sorting with Comparator

ArrayList

Iteration and Conditional Logic
