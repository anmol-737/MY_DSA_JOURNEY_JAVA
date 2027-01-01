package LOOPS;

import java.util.Scanner;

public class gcd_LCM2 {
    static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter 1st number ");
        int n1 = sc.nextInt();
        System.out.println("enter 2nd number ");
        int n2 = sc.nextInt();
        int n1copy = n1 , n2copy = n2;
        int rem = 0;
        while(n1%n2!=0) //long division method
        {
            rem = n1%n2;
            n1 = n2;
            n2 = rem;
        }
        int gcd = n2;
         int lcm = (n1copy*n2copy)/gcd; //property gcd*lcm = n1*n2
        System.out.println("gcd = "  + gcd);
        System.out.println("lcm = "  + lcm);
    }

}
