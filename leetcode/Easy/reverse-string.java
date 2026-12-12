// Problem: Reverse String
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/reverse-string/
// Solved on: 2026-12-12T20:58:39.399Z

class Solution {
    public void reverseString(char[] s) {
        int i =0 ;
        int l = s.length-1;
        while(i<l)
        {
            char temp = s[i];
            s[i]=s[l];
            s[l] = temp;
            l--;
            i++;

        }
        
    }
}