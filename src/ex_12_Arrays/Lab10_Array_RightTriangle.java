package ex_12_Arrays;

import java.util.Scanner;

public class Lab10_Array_RightTriangle {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number for rows for which we have draw the * right triangle: ");
        int n= sc.nextInt();

        for (int i = 0; i < n ; i++) {
            for (int j = 0; j <= i ; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
