package ex_11_Strings;

public class Lab02_StringBuilder_ReverseString {
    public static void main(String[] args) {
  /*      StringBuilder stringBuilder = new StringBuilder("Mansi");
        stringBuilder.append("Bhadoria");
        System.out.println("Original: " + stringBuilder);
        StringBuilder reverseStringBuilder = new StringBuilder(stringBuilder).reverse();
        System.out.println("Reverse: " +reverseStringBuilder);
        System.out.println("Still Original: "+stringBuilder);
        System.out.println("Still Reversed: " +reverseStringBuilder);
    */


        String str= new String("Mansi");
        System.out.println(str);
        // Reverse the String
        StringBuilder sb=   new StringBuilder(str);
        String reversed= sb.reverse().toString();
        System.out.println(reversed);
    }
}