package ex_12_Arrays;

public class Lab06_Array_Reverse {
    public static void main(String[] args) {
        int marks[]={4,8,12,16,20};
        //reverse the array

        for (int i = marks.length-1; i >=0 ; i--) {
            System.out.println(marks[i]);
        }
    }
}
