package ex_26_Exception_Handling;

public class Lab08_CustomException {
    public static void main(String[] args) {
        Lab07_Bank_Class SBI=new Lab07_Bank_Class("INR",100);
        Lab07_Bank_Class ICICI=new Lab07_Bank_Class("INR",250);
        Lab07_Bank_Class JP_morganChase=new Lab07_Bank_Class("USD",370);

        int total=SBI.add(ICICI);
        System.out.println(total);

        int total1=SBI.add(JP_morganChase);
        System.out.println(total1);
    }

}
