package ex_23_Static;

public class Lab01_Static_Block {
    public static void main(String[] args) {
A obj= new A();
        System.out.println("--------");
A obj1=new A();

    }
}
class A{
    //Static Block -- SB gets executed first & only Once
    static{
        System.out.println("Static Block");
    }

    //Default Constructor
    A(){
        System.out.println("DC");
    }
    //IIB
    //
    {
        System.out.println("IIB");
    }
}