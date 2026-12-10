// Problem: 69A - Young Physicist
// Platform: codeforces
// Contest: Contest-69
// Rating/Difficulty: 1000
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/69/submission/69
// Solved on: 2026-12-10T20:47:03.672Z

import java.util.*;
public class Main
  {
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int sumx =0,sumy = 0,sumz= 0;
      for(int i = 1; i<=n; i++)
        {
          int x= sc.nextInt();
          int y = sc.nextInt();
          int z = sc.nextInt();
          sumx= sumx+x;
          sumy =sumy+y;
          sumz =sumz+z;
        }
      System.out.println((sumx==0 && sumy==0 && sumz==0?"YES":"NO"));
    }
  }
