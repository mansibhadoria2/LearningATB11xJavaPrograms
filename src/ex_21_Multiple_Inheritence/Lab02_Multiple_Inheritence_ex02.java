package ex_21_Multiple_Inheritence;

public class Lab02_Multiple_Inheritence_ex02 {
    public static void main(String[] args) {
        child c1= new child();
        c1.money();
    }
}
interface mother{
    void money();
}
interface father{
    void money();
}
class child implements mother,father{

    @Override
    public void money() {
        System.out.println("Child's Money");
    }
}