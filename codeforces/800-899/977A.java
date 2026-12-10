// Problem: 977A - Wrong Subtraction
// Platform: codeforces
// Contest: Contest-977
// Rating/Difficulty: 800
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/977/submission/977
// Solved on: 2026-12-10T13:05:09.012Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        for(int i = 1; i<=k ; i++)
            {
                int rem = n%10;
                if(rem!=0)
                {
                    n = n-1;
                }
                else if(rem == 0)
                {
                    n = n/10;
                }
            }
        if(n>0)
        {
            System.out.println(n);
        }
        else
        {
                System.out.println(0);
            
        }
        
    }
}
