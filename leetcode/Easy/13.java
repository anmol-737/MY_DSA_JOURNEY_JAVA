// Problem: 13 Roman to Integer
// Platform: leetcode
// Contest: Easy
// Rating/Difficulty: Easy
// Language: Java
// Verdict: Accepted
// URL: https://leetcode.com/submissions/detail/2221395920/
// Solved on: 2026-12-20T18:32:04.329Z


class Solution {
    public int romanToInt(String s) {
        int ans = 0;

        for (int i = 0; i < s.length(); i++) {

            int curr = value(s.charAt(i));

            if (i + 1 < s.length() &&
                curr < value(s.charAt(i + 1))) {
                ans -= curr;
            } else {
                ans += curr;
            }
        }

        return ans;
    }

    public int value(char c) {
        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
        }
        return 0;
    }
}