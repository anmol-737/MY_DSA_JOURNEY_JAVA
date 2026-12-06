// Problem: Convert the Temperature
// Platform: leetcode
// Contest: Easy
// Rating/Difficulty: Easy
// Language: Java
// Verdict: Accepted
// URL: https://leetcode.com/submissions/detail/2210689971/
// Solved on: 2026-12-06T13:53:17.729Z

class Solution {
    public double[] convertTemperature(double celsius) {
        double kelvin= celsius +273.15;
        double farhenheit= (celsius*1.8)+32;
        double [] ans = {kelvin , farhenheit};
        
        return ans;
        
    }
}