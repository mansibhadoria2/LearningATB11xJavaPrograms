package ex_12_Arrays;

import java.util.Scanner;

public class Lab11_Arrays_Inverted_RightTriangle {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the number for rows for which we have draw the Inverted * right triangle: ");
        int n = sc.nextInt();

        for (int i = n; i >=1 ; i--) {
            for (int j = 1; j <= i ; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
