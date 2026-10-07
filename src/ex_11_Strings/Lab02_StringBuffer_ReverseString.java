package ex_11_Strings;

public class Lab02_StringBuffer_ReverseString {
    public static void main(String[] args) {
//        StringBuffer  stringBuffer = new StringBuffer("Mansi");
//        stringBuffer.append("Bhadoria");
//        System.out.println("Original :" + stringBuffer);
//        System.out.println("Reversed :" + stringBuffer.reverse());
//        System.out.println("Current value in stringBuffer() :" + stringBuffer);


                // Create the original buffer
                StringBuffer stringBuffer = new StringBuffer("Mansi");
                stringBuffer.append("Bhadoria");
                // Print original
                System.out.println("Original :" + stringBuffer);
                // Create a copy for reversal
                StringBuffer reversedBuffer = new StringBuffer(stringBuffer).reverse();
                // Print reversed
                System.out.println("Reversed :" + reversedBuffer);
                // Show that the original is still intact
                System.out.println("Still Original :" + stringBuffer);

    }
}
