// Problem: Dragons
// Platform: codeforces
// Contest: 1000
// Rating/Difficulty: 1000
// Language: Java
// Verdict: Accepted
// URL: https://codeforces.com/contest/230/submission/403116876
// Solved on: 2026-12-21T20:40:37.228Z

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt();
        int n = sc.nextInt();
        int [] x = new int[n]; //dragon"s strength
        int[] y = new int[n]; //bonus given
        int strength = s;
        boolean chk = true;
        
        //
        for(int i = 0 ; i<n ; i++)
            {
                x[i] = sc.nextInt();
                y[i] = sc.nextInt();
            } 
        for(int i = 0 ; i<n-1 ; i++) //selection sort
            {
                int pos = i;
                for (int j = i+1 ; j<n ; j++)
                    {
                        if(x[j]<x[pos])
                        {
                            pos = j;
                        }
                    }
                int temp = x[i];
                int temp2 = y[i];
                x[i] = x[pos];
                y[i] = y[pos];
                x[pos] = temp;
                y[pos]=temp2;
            }
        for(int i =0 ; i<n ; i++)
            {
               if(strength>x[i])
               {
                   strength = strength+y[i];
                   chk = true;
               }
               else if(strength<=x[i])
               {
                   chk = false;
                   break;
               }
            }
        if(chk == true)
        {
            System.out.println("YES");
        }
        if(chk == false)
        {
            System.out.println("NO");
        }
    }
}