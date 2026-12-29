package ex_26_Exception_Handling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Lab05_Throws {
    public static void main(String[] args) throws Exception {
        FileInputStream fileInputStream = new FileInputStream("C://a.log");
        int a = 10/0;
    }
    static void StringNull() throws Exception{
        String s1 = null;
        s1.trim();
    }
}
