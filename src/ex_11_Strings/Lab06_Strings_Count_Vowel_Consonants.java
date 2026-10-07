package ex_11_Strings;

import java.util.Scanner;

public class Lab06_Strings_Count_Vowel_Consonants {
    static void main(String[] args) {
        int vowel = 0;
        int consonant = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();
        str = str.toLowerCase();

      /*  for (int i = 0; i < str.length(); i++) {  //To parse or go through the entered string
            char ch = str.charAt(i); //to read the character i.e initalily it will give the very first character of the entered String
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowel++;
            } else
                consonant++;
        }*/



        System.out.println("Total Characters= "+str.length());
        System.out.println("Vowels count= " + vowel);
        System.out.println("Consonants count= " + consonant);
    }
}
