package ex_22_Instance_Initialisation_Block;

public class Lab01_IIB_Instance_Initialisation_Block {
    // IIB- Instance Initialisation Block
    // it run automatically as soon as object is created
    //In a class, we can have as many as IIB - there is no limit , all get executed
    // IIB is not DC

    public static void main(String[] args) {
        A obj= new A();
    }
}
class A{
    A(){
        System.out.println("DC");
    }
    {
        System.out.println("I am IIB");
    }
    {
        System.out.println("I am IIB - 2");
    }


}
