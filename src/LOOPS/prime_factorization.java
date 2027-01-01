package LOOPS;

import java.util.Scanner;

public class prime_factorization {
    static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int a = sc.nextInt();
        int i = 2;
        int count = 0;
        for(i = 2 ; i<Math.sqrt(a) ; i++)
        {
            if(a%i==0)
            {
                count++;
                break;
            }
        }
        if(count == 0 && a>0)
        {
            System.out.println("already a prime number only factors are 1 and number itself");
        }
        else if(count !=0)
        {
            while(a!=1)
            {
                if(a%i==0)
                {
                    System.out.println(i);
                    a = a/i;
                }
                else
                {
                    i++;
                }
            }
        }
        else if(a<=0)
        {
            System.out.println("NEITHER PRIME NOR COMPOSITE");
        }
    }
}
