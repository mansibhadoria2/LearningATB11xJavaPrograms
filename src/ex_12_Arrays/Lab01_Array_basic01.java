package ex_12_Arrays;

public class Lab01_Array_basic01 {
    public static void main(String[] args) {
        int a= 10;
        int marks[]={98, 86,91, 100, 93};
        System.out.println(marks.length);
        System.out.println(marks[4]);
        System.out.println(marks[2]);
        System.out.println(marks[0]);
        System.out.println(marks[3]);
        System.out.println(marks[1]);
      //  System.out.println(marks[-1]); // Exception- ArrayIndexOutOfBoundsException
      //  System.out.println(marks[8]);  // Exception- ArrayIndexOutOfBoundsException
    }
}
