package ex_11_Strings;

import java.util.Scanner;

public class Lab05_String_Palindrome {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a string for checking Palindrome: ");
        String userString= sc.next();
        System.out.println("Original String: "+userString);
       String newString=reversedString(userString);
        if(newString.equalsIgnoreCase((userString))){
            System.out.println("Its a Palindrome");
        } else
            System.out.println("Its not a palindrome");
    }

    private static String reversedString(String userString) {
        String reversedString="";
       reversedString=new StringBuilder(userString).reverse().toString();
        System.out.println("Reverse String: "+ reversedString);
        return reversedString;
    }
}

