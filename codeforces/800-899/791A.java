// Problem: 791A - Bear and Big Brother
// Platform: codeforces
// Contest: Contest-791
// Rating/Difficulty: 800
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/791/submission/791
// Solved on: 2026-12-06T19:40:33.999Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int count = 0;
        while(a<=b)
            {
                count++;
                a = a*3;
                b = b*2;   
            }
        System.out.println(count);
    }
}
