// Problem: A - Games
// Platform: codeforces
// Contest: Contest-268
// Rating/Difficulty: 800
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/268/submission/402981621
// Solved on: 2026-12-20T18:44:45.565Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] h = new int[n];
        int [] a = new int[n];
        int count = 0;
        for(int i = 0 ; i<n; i++)
            {
                h[i] = sc.nextInt();
                a[i]=sc.nextInt();
            }
        for(int i = 0 ; i<n; i++)
            {
                for(int j = 0 ; j<n ; j++)
                    {
                        if(h[i]==a[j])
                        {
                            count++;
                        }
                        
                    }
            }
        
        System.out.println(count);
    }
}