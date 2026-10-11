package ex_16_Polymorphism.Method_Overidding;

public class Lab01_RealExample_Automation {
    public static void main(String[] args) {
CommonToAll c1= new CommonToAll();
c1.commonMethod();

CommonToAll c2= new Chrome();
c2.commonMethod();

CommonToAll c3 = new Firefox();
c3.commonMethod();

//Chrome c4= new Firefox(); //not possible , not related to each other
    }
}
class CommonToAll{
    void commonMethod(){
        System.out.println("IE is running");
    }
}
class Chrome extends CommonToAll{
    @Override
    void commonMethod() {
        System.out.println("Chrome is Running");
    }
}
class Firefox extends CommonToAll{
    @Override
    void commonMethod() {
        System.out.println("Firefox is Running");
    }
}

