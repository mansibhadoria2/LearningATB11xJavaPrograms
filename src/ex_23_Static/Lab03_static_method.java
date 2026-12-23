package ex_23_Static;

public class Lab03_static_method {
    public static void main(String[] args) {
        A1 obj1= new A1();
        obj1.display();
        A1.commonMethod();
        System.out.println("=======");
    }
}
class A1 {
    static void commonMethod(){
        System.out.println("Static Method - common method across the program");
    }
    public void display(){
        System.out.println("Instance method- Non-static, called via object of class");
    }
}
