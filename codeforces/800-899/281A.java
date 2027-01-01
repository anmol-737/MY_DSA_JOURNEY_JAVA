// Problem: A - Word Capitalization
// Platform: codeforces
// Contest: Contest-281
// Rating/Difficulty: 800
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/281/submission/404324370
// Solved on: 2027-01-01T20:19:47.874Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String s = sc.nextLine();
        char[] arr = s.toCharArray();
        char ch = s.charAt(0);
        int a = (int)ch;
        int b = 0;
        if(a>=97 && a<=122)
        {
            b = (int)ch-32;
        }
        else
        {
            b = a;
        }
        ch = (char)b;
        arr[0] = ch;
        s = new String(arr);
        System.out.println(s); 
    }
}
