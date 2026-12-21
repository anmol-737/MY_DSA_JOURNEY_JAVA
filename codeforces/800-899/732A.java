// Problem: Buy a Shovel
// Platform: codeforces
// Contest: 800
// Rating/Difficulty: 800
// Language: Java
// Verdict: Accepted
// URL: https://codeforces.com/contest/732/submission/403108651
// Solved on: 2026-12-21T18:56:26.960Z

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int r = sc.nextInt();
        int c = 0;
        int i = 1;

        while(true)
        {
            int div = (k*i)-r;
            int rem = div%10;

            if(rem!=0 && (k*i)%10!=0)
            {
                c++;
            }
            else if (rem==0 || (k*i)%10==0)
            {
                c++;
                break;
            }
            i++;
        }

        System.out.println(c);
    }
}