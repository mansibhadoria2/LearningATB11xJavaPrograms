package ex_19_Super_Keyword;

public class Lab01_Super_Concept {
    public static void main(String[] args) {
Son s1= new Son(10);
//s1.details();
    }
}
class Father{
    Father(){
        System.out.println("Father-DC");
    }
    Father(int a){
        System.out.println("Father-PC");
    }
    void house(){
        System.out.println("Father's house");
    }
    void details(){
        System.out.println("Details of Father");
    }
}
class Son extends Father{
    Son(){
        System.out.println("Son-DC");
      //  super(); //DC of parent
    }

    Son(int a){
        System.out.println("Son-PC");
        super(20);
    }
    void house(){
        System.out.println("Son's house");
    }
    void details(){
        System.out.println("Details of Son");
        super.house();
        super.details();
        this.house();
    }

}
