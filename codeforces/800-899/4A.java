// Problem: Watermelon
// Platform: codeforces
// Contest: 800
// Rating/Difficulty: 800
// Language: Java
// Verdict: Accepted
// URL: https://codeforces.com/contest/4/submission/400772093
// Solved on: 2026-12-03T20:38:36.876Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int w = sc.nextInt();

        if(w>2 && w%2 == 0)
        {
            System.out.print("YES");    
        }
        else
        {
            System.out.print("NO");
 
        }
        
    }
}