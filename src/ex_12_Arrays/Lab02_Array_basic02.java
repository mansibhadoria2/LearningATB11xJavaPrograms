package ex_12_Arrays;

public class Lab02_Array_basic02 {
    public static void main(String[] args) {
        int marks[]= {69, 75, 88,94,100}; //

        //2nd way of array creation
        int marks1[] = new int[5]; //fixed size array
        int[] marks2 = new int[3];
         marks1[2]= 72;
         marks1[4]=85;
         marks1[0]=99;
         marks1[1]=68;
         marks1[3]=92;
        System.out.println(2);
        System.out.println(3);
        System.out.println(4);

        String[] args1=new String[3];
        args1[0]="Mansi";
        args1[2]="Manonit";
        args1[1]="Mivaan";
        System.out.println(args1[1]);
        System.out.println(args1[0]);
        System.out.println(args1.length);


    }
}











