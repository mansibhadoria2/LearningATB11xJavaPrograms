package ex_14_Constructors;

public class Lab01_DefaultConstructor {
    public static void main(String[] args) {
         child ch= new child();
         // ch= object reference
        // new child = object creation
        ch.sleep();
        ch.cry();
        ch.feed();
    }
}
class child{
    //attribute
    String name;
    int age;
 // behaviour
    void sleep(){
        System.out.println("Baby sleeps..!");
    }
    void cry(){
        System.out.println("Baby Cries..!");
    }
    void feed(){
        System.out.println("Baby feeds on Milk..!");
    }
    //default Constructor
    child(){
        System.out.println("Default Constructor called..");
    }
}
