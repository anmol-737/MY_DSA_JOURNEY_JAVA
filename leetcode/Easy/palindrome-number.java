// Problem: Palindrome Number
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/palindrome-number/
// Solved on: 2026-12-10T13:35:23.576Z

class Solution {
    public boolean isPalindrome(int x) {
        int k = x;
        int y = 0;
        boolean chk = false ;
        while(x!=0)
        {
            int rem = x%10;
            y = (y*10)+rem;
            x = x/10;
        }
        if(k<0)
        {
            chk = false;
        }
        else if(k==y)
        {
            chk =  true;
        }
        else if(k!=y)
        {
            chk =  false;
        }
        return chk;
    }

}