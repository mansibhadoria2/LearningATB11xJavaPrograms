package ex_17_Encapsulation;

public class Lab01_example {

    public static void main(String[] args) {
        User u1=new User("Mivaan","Miv123");
        System.out.println(u1.getUserName());
        System.out.println(u1.getUserPassword());
        u1.setUserName("Monith");
        System.out.println(u1.getUserName());

        u1.setUserPassword("Mivu1234", true);
        System.out.println(u1.getUserPassword());

        u1.setUserPassword("Monith123",false);
        u1.getUserPassword();
    }
}

class User{
    private String userName;
    private String userPassword;

    public User(String userName, String userPassword){
        this.userName=userName;
        this.userPassword=userPassword;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword, boolean isAdmin) {
        if(isAdmin){
            this.userPassword = userPassword;
        }
        else{
            System.out.println("Not Authorized to change UserPassword..!!");
        }
    }
}
