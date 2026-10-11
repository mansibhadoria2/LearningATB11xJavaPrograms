package ex_15_Inheritance.Multilevel_Inheritance;

public class Lab_realExampleMultiLevel {
    public static void main(String[] args) {
        Son S1= new Son();

        S1.function_GF();
        S1.function_father();
        S1.function_Son();

        GrandFather gf1=new Father();
        gf1.maintenance(); //father's function will execute
        //      Son s1= new GrandFather();  //Not Possible
        //      Son s2= new Father();  //Not Possible
        Father f1= new Son();
        f1.maintenance();

        GrandFather gf2=new GrandFather();
        gf2.maintenance();


    }
}

