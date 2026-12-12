// Problem: A - A Number Between Two Others
// Platform: codeforces
// Contest: Contest-2225
// Rating/Difficulty: 800
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/2225/submission/401923205
// Solved on: 2026-12-12T20:42:43.231Z

import java.util.*;
public class Main 
{
    public static void main(String[] args)
  {
      
      Scanner sc = new Scanner(System.in);
      int t = sc.nextInt();
      int i = 1;
        
      int sum = 0;
      boolean chk = false;
      for( i = 1 ; i<=t ; i++)
        {
          long x = sc.nextLong();
          long y = sc.nextLong();
          String s = (y/x>2)?"YES":"NO";
          System.out.println(s);
        }
    }
}
