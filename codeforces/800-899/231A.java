// Problem: Team
// Platform: codeforces
// Contest: 800
// Rating/Difficulty: 800
// Language: Java
// Verdict: Accepted
// URL: https://codeforces.com/contest/231/submission/401009450
// Solved on: 2026-12-05T17:14:27.749Z

import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    int n = sc.nextInt();
	    int count  = 0;
	    for(int i = 1 ; i<=n ; i++)
	    {
	        int a = sc.nextInt();
	        int b = sc.nextInt();
	        int c= sc.nextInt();
	        
	        if(a==1&&b==1||a==1&&c==1||b==1&&c==1)
            {
                count= count+1;
            }
	    }
        System.out.println(count);
	    
	}
}