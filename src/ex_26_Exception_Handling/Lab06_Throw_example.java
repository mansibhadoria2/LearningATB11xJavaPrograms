package ex_26_Exception_Handling;
import java.util.Scanner;

public class Lab06_Throw_example {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age");
        int age = sc.nextInt();
        validate(age);
    }

    private static void validate(int age) throws Exception {
        if (age < 18) {
            throw new Exception("You are not 18 or above 18.You can't vote");
        } else {
            System.out.println("You can caste the vote for Election");
        }
    }
}