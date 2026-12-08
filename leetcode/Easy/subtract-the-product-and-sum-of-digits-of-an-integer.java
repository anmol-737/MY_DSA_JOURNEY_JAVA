// Problem: Subtract the Product and Sum of Digits of an Integer
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/
// Solved on: 2026-12-08T17:01:10.376Z

class Solution {
    public int subtractProductAndSum(int n) {
        int sum = 0;
        int product = 1;
        while(n!=0)
        {
            int rem = n%10;
            sum = sum+rem;
            product = product*rem;
            n = n/10;
        }
        
        return product-sum;
    }
}