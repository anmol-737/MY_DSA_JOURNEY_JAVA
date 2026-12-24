// Problem: 337A - Puzzles
// Platform: codeforces
// Contest: Contest-337
// Rating/Difficulty: 900
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/337/submission/337
// Solved on: 2026-12-24T18:28:50.675Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int [] a = new int[m];
        int diff = 0;
        int max = 0;
        int min = 0;
        for(int i = 0; i<m ; i++)
        {
            a[i]=sc.nextInt();
        }
        for(int i = 0 ; i<m ; i++)
        {
            int pos = i;
            for(int j = i+1 ; j<m ; j++)
            {
                    if(a[j]<a[pos])
                    {
                       pos = j; 
                    }
            }
            int temp = a[i];
            a[i]=a[pos];
            a[pos] = temp;       
        }
        diff = a[m-1]; //comtains the max value
        for(int i = 0; i<=m-n ;i++)
        {
            min = a[i];
            max = a[i+(n-1)];
            int diff2 =max - min;
            if(diff2<diff)
            {
                diff = diff2;
            }
            else
            {
                continue;
            }
        }
        System.out.println(diff);
    }
}
