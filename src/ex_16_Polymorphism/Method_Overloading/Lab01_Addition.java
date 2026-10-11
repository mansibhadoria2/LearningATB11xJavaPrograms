package ex_16_Polymorphism.Method_Overloading;

public class Lab01_Addition {
    public static void main(String[] args) {
        Addition a1= new Addition();
//        a1.add(13, 67);
//        a1.add(11,54,79);
//        a1.add(10,4.65f);
        System.out.println(a1.add(13, 67));       // calls int,int
        System.out.println(a1.add(11, 54, 79));   // calls int,int,int
        System.out.println(a1.add(10, 4.65f));    // calls int,float
    }
}
class Addition{

    // In the same class,when a method with same name but different arguments and different return type.
    int add(int a , int b){
      return a+b;
    }
    int add(int a , int b, int c){
        return a+b+c;
    }
    float add(int a , float b){
        return a+b;
    }
}
