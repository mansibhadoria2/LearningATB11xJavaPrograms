package ex_12_Arrays;

import java.util.Scanner;

public class Lab05_Arrays_UserInput {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array(int) only");
        int size= sc.nextInt();

        int marks[]=new int[size];
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Enter the marks: ");
            marks[i]=sc.nextInt();
        }
        System.out.println("-------------");
        for (int i = 0; i < marks.length; i++) {
            System.out.println(marks[i]);
        }
        sc.close();
    }
}
