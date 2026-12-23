package ex_21_Multiple_Inheritence;

public class Lab03_Interview_Question {

    interface I11{} //possible
    interface I12{} //possible
    class A1{} //possible
    class B1{} //possible

    abstract class Pramod{
        abstract void pp();    //possible
    }
    class Test1 extends A1{}
    //class Test2 extends A1,B1{} // Multiple Inheritence in class is not allowed

    class Test3 implements I11{}
    class Test4 implements I12,I11{}

    class Test5 extends A1 implements I11,I12{} //possible

    //class Test6 implements I11 extends A1{}

    //interface I3 extends A1{}  //interface does not extends class

    interface i3 extends I11{};  //interface can extends another interface
    interface i4 extends I11,I12{};  //possible

  //  interface I13 implements I11{} //Interface do not implement

  /*  Class extends Class (class A extends B)
    Interface extends Interface (interface A extends B)
    Class implements Interface (class A implements B)
    An Interface cannot implement anything.*/
}

