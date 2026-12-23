package ex_25_WrapperClass;

public class Lab01_WrapperClass_example1 {
    public static void main(String[] args) {
        int a = 60;
        String str1= "10";

        Integer a0= a;
        System.out.println(a0);

        //String to Primitive
        int a1= Integer.parseInt(str1);
        System.out.println(a1);

        //String to Wrapper
        Integer a2=Integer.valueOf(str1);
        System.out.println(a2);

        //Wrapper to String
     System.out.println(a2.toString());

    }

}
