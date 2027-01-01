package LOOPS;
import java.util.*;
public class gcd_nd_lcm {
    static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter 1st number ");
        int n1 = sc.nextInt();
        System.out.println("enter 2nd number ");
        int n2 = sc.nextInt();
        int c = n1<n2? n1:n2;
        int gcd= 0 , lcm =0;
        int i = 1;
        while(i<c)
        {
            if(n1%i==0 &&n2%i==0)
            {
                gcd = i;
            }
            i++;
        }
        int j = 1;
        while (j<n1*n2)
        {
            if(j%n1==0 && j%n2==0)
            {
                lcm = j;
                break;
            }
            j++;
        }
        System.out.println("gcd = "  + gcd);
        System.out.println("lcm = "  + lcm);
    }

}
