// Problem: Running Sum of 1d Array
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/running-sum-of-1d-array/
// Solved on: 2026-12-14T17:01:18.565Z

class Solution {
    public int[] runningSum(int[] nums) {
        int l = nums.length;
        int[] runningSum = new int[l];
        int sum = 0;
        for(int i = 0 ; i<l ; i++)
        {
            sum = sum + nums[i];
            runningSum[i] = sum;
        }
        return runningSum;
        
    }
}