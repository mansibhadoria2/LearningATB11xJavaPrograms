package ex_18_Access_Modifier.Police;

public class Inspector {
    private int gun;
    String ICard;

    //Parameterizied Constructor
    public  Inspector(int bullet) {
        this.gun = bullet;
    }

    //method/behaviour
    protected void canIshoot(){
        System.out.println("Yes, You can shoot");
    }

}
