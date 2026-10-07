package ex_12_Arrays;

import java.util.Scanner;

public class Lab12_Array_Multiplication {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of the matrix for multilplication: ");
        int matrix_size = sc.nextInt();

        for (int i = 0; i < matrix_size ; i++) {
            for (int j = 0; j < matrix_size; j++) {
                System.out.print(i * j +" ");
            }
            System.out.println(" ");
        }
    }
}
