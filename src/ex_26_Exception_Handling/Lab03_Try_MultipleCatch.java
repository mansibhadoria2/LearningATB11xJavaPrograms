package ex_26_Exception_Handling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Lab03_Try_MultipleCatch {
    public static void main(String[] args) {
        System.out.println("Enter Number to divide it by 100");
        Scanner sc= new Scanner(System.in);

        try {
            int input=sc.nextInt();
            int a= 100/input;
            System.out.println("Result="+a);
        } catch (ArithmeticException e) {
            System.out.println("Invalid request.Number can't be divided bt zero.");
        }
        catch (NumberFormatException |InputMismatchException e) {
            System.out.println("Please enter a valid integer.");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid request.Please enter a valid integer.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
