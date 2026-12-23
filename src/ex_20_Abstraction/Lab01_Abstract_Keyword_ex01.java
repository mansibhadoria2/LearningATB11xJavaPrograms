package ex_20_Abstraction;

public class Lab01_Abstract_Keyword_ex01 {
    public static void main(String[] args) {
     //   Father f1= new Father(); //Not possible-- 'Father' is abstract; cannot be instantiated
        Father f1= new Son();
        f1.loan50K();
        f1.loan25k();
        System.out.println("-----------------");
        Son s1= new Son();
        s1.Loan_Details();
    }
}
abstract class Father{
    abstract void loan50K();
    void loan25k(){
        System.out.println("Father paid : Loan of 25k");
    }
}
class Son extends Father{

    @Override
    void loan50K() {
        System.out.println("Son will pay the Father's existing loan of 50k.");
    }

    @Override
    void loan25k() {

        System.out.println("Son has separate 25K loan.");
    }

    void Loan_Details(){
        loan25k();
        super.loan25k();
        loan50K();
    }
}
