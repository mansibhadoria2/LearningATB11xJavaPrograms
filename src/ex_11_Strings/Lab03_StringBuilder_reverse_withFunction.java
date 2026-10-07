package ex_11_Strings;

public class Lab03_StringBuilder_reverse_withFunction {
    public static String reverseString(String str){
        StringBuilder sb= new StringBuilder(str);
        return sb.reverse().toString();
 }

    static void main(String[] args) {
        String string= new String("Mansi");
        System.out.println("Original: "+string);
        System.out.println("Reversed: "+reverseString(string) );
    }
}
