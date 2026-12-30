// Problem: Divisible and Non-divisible Sums Difference
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/divisible-and-non-divisible-sums-difference/
// Solved on: 2026-12-30T18:24:38.579Z

class Solution {
    public int differenceOfSums(int n, int m) {
        int ans  = 0;
        for(int i = 1 ; i<=n ; i++)
        {
            if(i%m==0)
            {
                ans-=i;
            }
            else
            {
                ans+=i;
            }
        }
        return ans;
        
    }
}