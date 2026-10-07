package ex_14_Constructors;

import org.w3c.dom.ls.LSOutput;

public class Lab03_ParametrizedConstructor {
    public static void main(String[] args) {
        Cars c1= new Cars();

        System.out.println(c1.name);
        System.out.println(c1.year);
        System.out.println(c1.model);
        System.out.println("---------------");

        Cars c2 = new Cars("Maruti Suzuki","Swift",2020);
        System.out.println(c2.name);
        System.out.println(c2.model);
        System.out.println(c2.year);
        System.out.println("----------");

        Cars c3 = new Cars("Toyota", "Fortuner",2022);
        System.out.println(c3.name);
        System.out.println("----------");
        System.out.println(c2.name);
        System.out.println("----------");
        System.out.println(c3.name);

    }

}
class Cars{
    String name;
    int year;
    String model;

    Cars(){
        System.out.println("Inside the DC");
        name="Unknown Car";
        year= 1990;
        model="Unknown model";
    }

    Cars(String name,String model,int year){
        System.out.println("Inside the PC");
       this.name=name;
       this.model=model;
       this.year=year;
    }
}
