package LOOPS;

import java.util.Scanner;

public class rotate_number_2 {

    static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter number to be rotated : ");
        int n = sc.nextInt();
        System.out.print("enter number of times you want number to be rotated : ");
        int k = sc.nextInt();
        int m = n;
        int digit = 0;
        int rotated = 0;
        while (n != 0) {
            n = n / 10;
            digit++;
        }
        if(k!=digit)
        {
            k = k%digit; // to convert very large numbers into smaller (less than number of digit)

        }
        if(k<0) // top convert -ve rotation nto equivalent positive
        {
            k = k+digit;
        }

        if (k > 0) {
            int r = m % (int) Math.pow(10, k);
            int q = m / (int) Math.pow(10, k);
            rotated = r * (int) Math.pow(10, (digit - k)) + q;
        }
        else if (k == digit || k == (-digit) || k==0) {
            rotated = m;
        }
        System.out.println(rotated);
    }
}
