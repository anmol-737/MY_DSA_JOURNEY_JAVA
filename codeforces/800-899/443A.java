// Problem: 443A - Anton and Letters
// Platform: codeforces
// Contest: Contest-443
// Rating/Difficulty: 800
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/443/submission/443
// Solved on: 2026-12-27T19:14:43.317Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int l = s.length();
        String s2 = "";
        int c = 0;
        for(int i=1 ; i<l-1 ; i++)
            {
                for(int j = i+1 ; j<l-1 ; j++)
                    {
                        if(s.charAt(i)==s.charAt(j) && s.charAt(i)!=','&& s.charAt(j)!=',')
                        {
                            s = s.substring(0,j) +' '+s.substring(j+1);
                        }
                    }
            }
        for(int i=1 ; i<l-1 ; i++)
            { 
                if(s.charAt(i)!=' '&& s.charAt(i)!=',')
                {
                    s2 = s2+s.charAt(i);
                }
            }
        c = s2.length();
        
        System.out.println(c);

        
    }
}
