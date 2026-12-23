package ex_23_Static;

public class Lab05_static_webAutomation {
    public static void main(String[] args) {
        Driver obj=new Driver();
        System.out.println(Driver.driver);

        Driver D1=new Driver();
        System.out.println(D1.driver);

    }

}

class Driver{
    static String driver= "Chrome";
}
