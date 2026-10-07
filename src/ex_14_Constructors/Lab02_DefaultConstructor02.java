package ex_14_Constructors;

public class Lab02_DefaultConstructor02 {
    public static void main(String[] args) {
        car c1= new car();
        System.out.println(c1.name);
        System.out.println(c1.year);
        System.out.println(c1.cost);
        System.out.println("--------");

        car c2=new car();
        c2.name="Tesla";
        c2.year=2026;

        System.out.println(c2.name);
        System.out.println(c2.year);
        System.out.println(c2.cost);
    }
}
class car{
    String name;
    int year;
    double cost;

    car(){
        name="Unknown car";
        year= 1990;
        cost = 50000.50;
    }
}
