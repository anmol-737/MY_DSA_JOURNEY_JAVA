// Problem: 266A - Stones on the Table
// Platform: codeforces
// Contest: Contest-266
// Rating/Difficulty: 800
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/266/submission/266
// Solved on: 2026-12-18T15:43:53.827Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        String s = sc.nextLine();
        int c = 0;
        int i =0;
        int p = 0;
        for(i = 0 ; i<n-1 ; i++)
            {
                if(s.charAt(i)==s.charAt(i+1))
                {
                    c++;
                }
                
            }
        System.out.println(c);
    }
}
