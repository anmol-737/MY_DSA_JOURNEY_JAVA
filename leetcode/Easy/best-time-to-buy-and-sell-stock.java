// Problem: Best Time to Buy and Sell Stock
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
// Solved on: 2026-12-11T17:59:14.426Z

class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int min = prices[0];
        for(int i =0 ; i<prices.length; i++)
        {
            int p = prices[i]-min;
            if(p>profit)
            {
                profit = p;
            }
            if(prices[i]<min)
            {
                min = prices[i];
            }
        }
        return profit;
    }
}