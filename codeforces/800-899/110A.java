// Problem: A - Nearly Lucky Number
// Platform: codeforces
// Contest: Contest-110
// Rating/Difficulty: 800
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/110/submission/402496118
// Solved on: 2026-12-16T17:11:24.617Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        int c = 0;
        long r;
        long k = n;
        while(n!=0)
            {
                r = n%10;
                if(r==4 || r==7)
                {
                    c++;
                }
                n = n/10;
            }
        if(c==4 || c==7)
        {
            System.out.println("YES");
        }
        else
        {
            System.out.println("NO");
        }
    }
}
