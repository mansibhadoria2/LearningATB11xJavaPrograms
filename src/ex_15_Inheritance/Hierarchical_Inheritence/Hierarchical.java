package ex_15_Inheritance.Hierarchical_Inheritence;

public class Hierarchical {
    public static void main(String[] args) {
        BaseClass B1 = new BaseClass();
        B1.logIn();

        SubClass1 S1 = new SubClass1();
        S1.function_SB1();
        S1.logIn();
        S1.logOut();

        SubClass2 S2 = new SubClass2();
        S2.function_SB2();
        S2.logIn();
        S2.logOut();

        SubClass3 S3 = new SubClass3();
        S3.function_SB3();
        S3.logIn();
        S3.logOut();
    }
}

class BaseClass {
    void logIn() {
        System.out.println("Logged In..!");
    }

    void logOut() {
        System.out.println("Logged Out..!");
    }
}

class SubClass1 extends BaseClass {
    void function_SB1() {
        System.out.println("----------");
        System.out.println("In SubClass1");
    }
}

class SubClass2 extends BaseClass {
    void function_SB2() {
        System.out.println("----------");
        System.out.println("In SubClass2");
    }
}

class SubClass3 extends BaseClass {
    void function_SB3() {
        System.out.println("----------");
        System.out.println("In SubClass3");
    }
}
