package ex_23_Static;

public class Lab04_Static_RealExample {
    public static void main(String[] args) {

        System.out.println(ATest.SeniorTestAnalyst);
        System.out.println(ATest.Job);
        ATest.doAssignment();
        ATest.joinZoomForClass();

        ATest amit = new ATest();
        amit.setName("Manonit");
        amit.setPhone("976543210");

        ATest lucky = new ATest();
        lucky.setName("Mivaan");
        lucky.setPhone("988765456");
    }
}

class ATest {
    //static method
    static {
        System.out.println("Load the class?, I will execute");
    }
//IIB
    {
        System.out.println("IIB - this is called when Object is created!");
    }

    private String name; // non static
    private String phone;
    static String Job = "AutomationTester";
    static String SeniorTestAnalyst = "Mansi";

//Getter Setter methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    static void doAssignment() {
        //System.out.println(phone); // Static method can't access the non-static variables
        System.out.println("Do Assignment");
    }

    static void joinZoomForClass() {
        System.out.println("Class Joined!");
    }


    void howTheyAssignment() {
        System.out.println("It is different!");
    }
}
