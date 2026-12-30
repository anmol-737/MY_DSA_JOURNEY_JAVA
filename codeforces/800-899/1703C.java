// Problem: 1703C - Cypher
// Platform: codeforces
// Contest: Contest-1703
// Rating/Difficulty: 800
// Language: Java 21
// Verdict: Accepted
// URL: https://codeforces.com/contest/1703/submission/1703
// Solved on: 2026-12-30T20:44:28.723Z

import java .util.*;
public class Main {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(); 
        for(int i = 1 ; i<=t ; i++)
            {
                int n = sc.nextInt(); //n = number of wheels
                int [] wheels_digits = new int[n]; //STORES ORIGINAL DIGITS ON WHEEL
                int [] number_of_changes = new int[n]; // STORES NUMBER OF CHANGES ON EACH WHEEL
                for(int j = 0 ; j<n ; j++)
                    {
                        wheels_digits[j] = sc.nextInt(); //INPUTU OF EACH ORIGINAL DIGIT
                    }
                for(int  k= 0 ; k<n ; k++) // which wheel
                    {
                        number_of_changes[k] = sc.nextInt(); /* INPUTTING NUMBER OF CHANGES ON EACH WHEEL ONE BY ONE K DENOTES WHEEL NUMBER*/
                        String s = sc.next(); // THE CHANGES ON EACH WHEEL TAKEN AS STRING
                        for( int m = 0 ; m<s.length() ; m++) //which move character
                            {
                                char ch =  s.charAt(m);
                                if(ch=='D')
                                {
                                    wheels_digits[k] = wheels_digits[k]+1;
                                    if(wheels_digits[k] ==10)
                                    {
                                        wheels_digits[k] = 0;
                                    }
                                }
                                else if(ch == 'U')
                                {
                                    wheels_digits[k] = wheels_digits[k]-1;
                                    if(wheels_digits[k] ==-1)
                                    {
                                        wheels_digits[k] = 9;
                                    }
                                }
                            }
                    }
                for(int p = 0 ; p<n ; p++)
                    {
                        System.out.print(wheels_digits[p] + " ");
                    }
            }
        
    }
}
