package ex_26_Exception_Handling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Lab01_ExceptionHandling {
    public static void main(String[] args) throws FileNotFoundException {
        String a= args[0];  //if run without argument-->ArrayIndexOutOfBoundsException
        int a1= Integer.parseInt(a); // if String-->NumberFormatException
        int res= 100/a1;//if divide by 0 --> ArithmeticException
        System.out.println(res);

        // Checked Exception
        FileInputStream fileInputStream = new FileInputStream("C://testdata.txt");
                          //in MAC there is no C drive, so it will give this exception-->FileNotFoundException

        String name= null;
        name.trim(); // java.lang.NullPointerException
    }
}
