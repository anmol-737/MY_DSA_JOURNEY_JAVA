// Problem: A - Soldier and Bananas
// Platform: codeforces
// Contest: Contest-546
// Rating/Difficulty: 800
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/546/submission/401339537
// Solved on: 2026-12-08T16:49:30.801Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int n = sc.nextInt();
        int w = sc.nextInt();
        int sum = 0;
        int output = 0;
        for(int i = 1 ; i<=w ; i++)
            {
                sum = sum+(k*i);
            }
        if(sum>n)
        {
            output = -(n-sum);
        }
        else if(sum<n || sum == n)
        {
            output = 0;
        }
        System.out.println(output);
    }
}