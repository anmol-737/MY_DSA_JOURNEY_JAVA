// Problem: 160A - Twins
// Platform: codeforces
// Contest: Contest-160
// Rating/Difficulty: 900
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/160/submission/160
// Solved on: 2026-12-21T19:41:50.229Z

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] a = new int[n];
        int count = 0;
        int sum = 0 ;
        int summax = 0;
        for(int i = 0 ; i<n ; i++)
            {
                a[i] = sc.nextInt();
                sum = sum+a[i];
            }
        
        for(int i = 0 ; i<n-1 ; i++) //selection sort
            {
                int pos = i;
                for (int j = i+1 ; j<n ; j++)
                    {
                        if(a[j]<a[pos])
                        {
                            pos = j;
                        }
                    }
                int temp = a[i];
                a[i] = a[pos];
                a[pos] = temp;
            }
        for(int i = n-1 ; i>=0 ; i--)
            {
                summax = summax+a[i];
                if(summax>(sum-summax))
                {
                    count++;
                    break;
                }
                else
                {
                    count++;
                }
            }
        System.out.println(count);
        
    }
}
