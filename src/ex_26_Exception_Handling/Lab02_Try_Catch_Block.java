package ex_26_Exception_Handling;

import java.util.Scanner;

public class Lab02_Try_Catch_Block {
    public static void main(String[] args) {
        System.out.println("Enter Number to divide it by 100");
        Scanner sc= new Scanner(System.in);

        try {
            int input=sc.nextInt();
            int a= 100/input;
            System.out.println("Result="+a);
        } catch (Exception e) {
            System.out.println("Invalid request.Number can't be divided bt zero.");
        }
    }
}
