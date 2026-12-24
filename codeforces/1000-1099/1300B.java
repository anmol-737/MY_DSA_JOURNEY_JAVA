// Problem: Assigning to Classes
// Platform: codeforces
// Contest: 1000
// Rating/Difficulty: 1000
// Language: Java
// Verdict: Accepted
// URL: https://codeforces.com/contest/1300/submission/403544153
// Solved on: 2026-12-24T19:49:44.802Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int t = sc.nextInt();
        int n;
        
        
        
        for(int i = 0; i<t ; i++)
        {
            n = sc.nextInt();
            int []a= new int[2*n];
            for(int j = 0 ; j<2*n;  j++)
            {
                a[j]= sc.nextInt();                
            }
                Arrays.sort(a);
                int element1 =a[n];
                int element2 = a[(n-1)];
                int diff  = Math.abs(element1-element2);
                System.out.println(diff);

        
        }
    }
}
