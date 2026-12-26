// Problem: Presents
// Platform: codeforces
// Contest: 800
// Rating/Difficulty: 800
// Language: Java
// Verdict: Accepted
// URL: https://codeforces.com/contest/136/submission/403756991
// Solved on: 2026-12-26T19:09:06.303Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] a = new int[n];
        int [] b = new int[n];
        
        for(int i = 0 ; i<n ; i++)
            {
                a[i] = sc.nextInt();
                b[a[i]-1]= i+1;
            }
        for(int i = 0 ; i<n ; i++)
            {
                System.out.println(b[i]);
            }
        
    }
}