// Problem: 734A - Anton and Danik
// Platform: codeforces
// Contest: Contest-734
// Rating/Difficulty: 800
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/734/submission/734
// Solved on: 2026-12-14T16:49:05.704Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        String s= sc.nextLine();
        
        int l = s.length();
        int count_Anton = 0;
        int count_Danik=0;
        for(int i = 0; i<l ; i++)
            {
                char ch = s.charAt(i);
                if(ch == 'A')
                {
                    count_Anton++;
                }
                else if(ch == 'D')
                {
                    count_Danik++;           
                }     
            }
        if(count_Anton > count_Danik)
        {
            System.out.println("Anton");
        }
        else if(count_Anton<count_Danik)
        {
            System.out.println("Danik");
        }
        else if(count_Anton == count_Danik)
        {
            System.out.println("Friendship");
        }
    }
}
