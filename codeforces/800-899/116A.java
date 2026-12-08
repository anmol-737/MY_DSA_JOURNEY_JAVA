// Problem: 116A - Tram
// Platform: codeforces
// Contest: Contest-116
// Rating/Difficulty: 800
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/116/submission/116
// Solved on: 2026-12-08T19:31:56.713Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] a = new int[n];
        int [] b = new int[n]; 
        int inside_train =0 ;
        int [] capacity = new int[n];
        int max = 0;

        for(int i = 0; i<=(n-1) ; i++ )
            {
                a[i] = sc.nextInt();
                b[i] = sc.nextInt();
                inside_train= inside_train + b[i]-a[i];
                capacity[i] = inside_train;
            }
        for (int i = 0 ; i<=(n-1) ; i++)
            {
                if(capacity[i]> max)
                {
                    max = capacity[i];
                }
                else
                    continue;
            }
        
            
        System.out.println(max);
    }
}
