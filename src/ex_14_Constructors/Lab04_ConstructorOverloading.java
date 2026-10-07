package ex_14_Constructors;

public class Lab04_ConstructorOverloading {
    public static void main(String[] args) {
Person P1= new Person();
        System.out.println(P1.name);
        System.out.println(P1.age);
        System.out.println(P1.PhoneNo);
        System.out.println(P1.Address);

        Person P2=new Person("Mansi",33,913898945,"A503-FT");
        System.out.println(P2.name);
        System.out.println(P2.age);
        System.out.println(P2.PhoneNo);
        System.out.println(P2.Address);

        Person P3=new Person("Mansi",33,913898945);
        System.out.println(P3.name);
        System.out.println(P3.age);
        System.out.println(P3.PhoneNo);
        System.out.println(P3.Address);
    }
}
class Person{
    String name;
    int age;
    long PhoneNo;
    String Address;

    Person(){
        System.out.println("----DC----");
        name="Unknown";
        age= 0;
        PhoneNo=0;
        Address="NA";
    }
    Person(String name,int age,long PhoneNo, String Address){
        System.out.println("-----PC-----");
        this.name=name;
        this.age=age;
        this.PhoneNo=PhoneNo;
        this.Address=Address;
    }
    Person(String name,int age,long PhoneNo){
        System.out.println("----------");
        this.name=name;
        this.age=age;
        this.PhoneNo=PhoneNo;
    }
}
