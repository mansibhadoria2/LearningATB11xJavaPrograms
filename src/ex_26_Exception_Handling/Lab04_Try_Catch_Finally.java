package ex_26_Exception_Handling;

import java.util.Scanner;

public class Lab04_Try_Catch_Finally {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter any integer");

        try {
            int input= sc.nextInt();
            int a= 100/input;
            System.out.println("Given Number "+input+" divisible by 100. Result is="+a);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Finally Block--> its always get executed by the end of the program");
            sc.close();
        }

    }
}
