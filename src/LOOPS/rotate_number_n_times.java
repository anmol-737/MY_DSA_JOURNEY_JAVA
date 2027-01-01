package LOOPS;
import java.util.*;

public class rotate_number_n_times {
    static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter number to be rotated : ");
        int n = sc.nextInt();
        System.out.print("enter number of times you want number to be rotated : ");
        int k = sc.nextInt();
        int m = n;
        int digit = 0;
        int rotated = 0;
        while(n !=0)
        {
            n = n /10;
            digit++;
        }

        if(k>digit) //for test cases where we have to rotate the number more then the number of its digits
        {
            k = k%digit;
        }

        if(k >0)
        {
            int r = m % (int)Math.pow(10, k);
            int q = m / (int)Math.pow(10,k);
            rotated =r*(int)Math.pow(10,(digit-k))+q;
        }

        else if(k<0)
        {
            int n2 = -k;
            int r = m % (int)Math.pow(10, digit-n2);
            int q = m / (int)Math.pow(10,digit-n2);
            rotated =r*(int)Math.pow(10,n2)+q;
        }
        else if(k==digit|| k==(-digit))
        {
            rotated = m;
        }
        System.out.println(rotated);
    }
}
