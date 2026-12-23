package ex_23_Static;

public class Lab01_static_variable {
    public static void main(String[] args) {

        ABC  obj = new ABC(12);
        obj.display(); //o/p-- 12
        System.out.println(ABC.b);  //o/p--36
        System.out.println("==========");

        ABC obj1= new ABC(24);
        obj1.display(); //o/p--24
        System.out.println(ABC.b); //o/p--36
    }
}
class ABC{
    int a ; //Non-Static/ Instance variable/ fields/ properties
    static int b= 36;

    ABC(int a){
        this.a=a;
    }
    void display(){
        System.out.println(this.a);
    }
}
