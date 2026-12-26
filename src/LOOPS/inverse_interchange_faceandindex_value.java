package LOOPS;

import java.util.Scanner;

public class inverse_interchange_faceandindex_value {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the number");
        int n = sc.nextInt();
        int k =n;
        int count = 0;
        int face_value;
        int inv = 0;

        while(n!=0)
        {
            n = n/10;
            count++;

        }

        for(int index = 1; index <=count; index++)
        {
            face_value = k%10;//took a face value from index

            inv = inv+ (index *(int)(Math.pow(10,face_value-1)));
            k = k/10;
        }
        System.out.println(inv);
    }
}