// Problem: A - Elephant
// Platform: codeforces
// Contest: Contest-617
// Rating/Difficulty: 800
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/617/submission/401615493
// Solved on: 2026-12-10T20:21:26.751Z

import java.util.*;
public class Main
  {
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      int x = sc.nextInt();
      int steps = (x%5==0? x/5 :(x/5)+1);
      System.out.println(steps);
    }
  }
