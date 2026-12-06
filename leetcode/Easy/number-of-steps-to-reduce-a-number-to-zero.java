// Problem: Number of Steps to Reduce a Number to Zero
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/
// Solved on: 2026-12-06T20:09:03.038Z

class Solution {
    public int numberOfSteps(int num) {
        int count =0;
        while(num>0)
        {
            if(num%2==0)
            {
                num = num/2;
                count++;
            }
            else
            {
                num = num-1;
                count++;
            }
        }
        return count;
        
    }
}