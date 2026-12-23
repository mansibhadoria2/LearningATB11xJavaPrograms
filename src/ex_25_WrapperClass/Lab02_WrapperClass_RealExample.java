package ex_25_WrapperClass;

public class Lab02_WrapperClass_RealExample {
    public static void main(String[] args) {
SmartPhone iPhone= new SmartPhone(1,"IPhone18",130000.00);
SmartPhone onePlus= new SmartPhone(2,"OnePlus16",104999.00);

        iPhone.setPrice(145000.00);
        iPhone.getPrice();

        onePlus.enterCard();
        onePlus.calling();
    }
}
class SmartPhone extends old_Keypad_Phone{
    //IIB
    {
        System.out.println("IIB");
    }
    // Instance variables
    private Integer phone;
    private String name;
    private Double price;
    static String serviceProvider;

//Static block
    static {
        System.out.println("Static block executed");
        serviceProvider="Airtel";
    }
//Getter and Setter methods
    public Integer getPhone() {
        return phone;
    }

    public void setPhone(Integer phone) {
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    void display(){
        System.out.println(this.name+this.phone+this.price);
    }

    //Default Constructor
    SmartPhone(){
        System.out.println("DC-->Smartphone");
    }

//Parameterized Constructor
    public SmartPhone(Integer phone, String name, Double price) {
        super.calling();
        this.phone = phone;
        this.name = name;
        this.price = price;
        System.out.println("PC-->SmartPhone");
    }
    //method overriding
    @Override
    void calling(){
        System.out.println("Calling--> by Touchpad");
    }

    //method Overloading
    void priceChange(Integer price){
        System.out.println("Change price in Integers");
    }
    void priceChange(Double price){
        System.out.println("Change price in decimals");
    }
    void display(Double price) {
        this.price = price;
        System.out.println("Price: " + this.price);
    }
    //overidden calling() is now overloaded
void calling(String ContactName){
    System.out.println("Calling contact: "+this.name);

}
}

class old_Keypad_Phone implements SIMCard{
    void calling(){
        System.out.println("Calling--> by Keypad");
    }
    @Override
    public void enterCard() {
        System.out.println("SIMCard detected..!");
    }
}
//Interface
interface SIMCard{
    void enterCard();
}
