// Problem: Calculating Function
// Platform: codeforces
// Contest: 800
// Rating/Difficulty: 800
// Language: Java
// Verdict: Accepted
// URL: https://codeforces.com/contest/486/submission/402853219
// Solved on: 2026-12-19T18:24:30.628Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long sum = 0;
        long quo = n/2;
        if(n%2==0)
        {
            sum = sum + quo;
        }
        else
        {
            sum =sum+(quo*(1))-n;            
        }        
        System.out.println(sum);
    }
}