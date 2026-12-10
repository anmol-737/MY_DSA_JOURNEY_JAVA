// Problem: 617A - Elephant
// Platform: codeforces
// Contest: Contest-617
// Rating/Difficulty: 800
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/617/submission/617
// Solved on: 2026-12-10T20:10:23.165Z

import java.util.*;
public class Main
  {
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      int x = sc.nextInt();
      int steps = 0;
      while(x>=0)
        {
          if(x>=5)
          {
            x=x-5;
            steps++;
          }
          else if(x==4)
          {
            x= x-4;
            steps++;
          }
          else if(x==3)
          {
            x=x-3;
            steps++;
          }
          else if(x==2)
          {
            x= x-2;
            steps++;
          }
          else if(x==1)
          {
            x=x-1;
            steps++;
          }
          else if(x==0)
          {
            break;
          }
        }
      System.out.println(steps);
    }
  }
