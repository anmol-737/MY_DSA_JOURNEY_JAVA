package LOOPS;

import java.util.Scanner;

public class interchange_faceandindex_value2 {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the number");
        int n = sc.nextInt();
        int face_value_original;
        int index_original= 1;
        int inv = 0;
        while(n!=0)
        {
            face_value_original = n%10;
            int new_index = face_value_original;
            int new_face_value = index_original;

            inv = inv + (new_face_value*((int)Math.pow(10, (new_index-1))));
            n = n/10;
            index_original++;

        }
        System.out.println(inv);

    }
}
