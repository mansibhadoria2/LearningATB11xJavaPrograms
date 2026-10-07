package ex_12_Arrays;

public class Lab04_Array_max_min_number {
    public static void main(String[] args) {
        int marks[] = {45, 37, 66, 13, 25, 79, 41, 82, 58, 96};

        int max_number=get_max_Number(marks);
        System.out.println("Maximum marks = "+max_number);

        int min_number= get_min_Number(marks);
        System.out.println("Minimum marks = "+min_number);
    }

    private static int get_min_Number(int[] marks) {
        int min= marks[0];
        for (int i = 0; i < marks.length; i++) {
            if(marks[i]<min){
                min=marks[i];
            }
        }

        return min;
    }

    private static int get_max_Number(int[] marks) {
        int max=marks[0];
        for (int i = 0; i < marks.length ; i++) {
            if (marks[i]>max){
                max=marks[i];
            }
        }
        return max;
    }
}