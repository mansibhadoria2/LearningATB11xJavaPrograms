package ex_11_Strings;

import java.util.Scanner;

public class Lab04_String_Reverse_UserInput {
   public static String reverseString(String str){
       String reverseUserInput= new StringBuilder(str).reverse().toString();
       return reverseUserInput;
   }
   public static void main(String[] args) {
       Scanner sc=  new Scanner(System.in);
       System.out.println("Enter a String");
       String userInput= sc.next();
       System.out.println("Original String: "+userInput);
       System.out.println("Reversed String: " +reverseString(userInput));
   }
}
