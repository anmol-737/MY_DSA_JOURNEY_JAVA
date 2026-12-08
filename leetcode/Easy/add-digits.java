// Problem: Add Digits
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/add-digits/
// Solved on: 2026-12-08T20:11:45.662Z

class Solution {
    public int addDigits(int num) {
        int digit = 0;
        if(num%9!=0)
        {
            digit = num%9;
        } 
        else if(num%9==0 && num!=0)
        {
            digit = 9;
        } 
        else if(num ==0)
        {
            digit = 0;
        }
        return digit;   
    }
}