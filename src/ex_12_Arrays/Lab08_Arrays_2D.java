package ex_12_Arrays;

public class Lab08_Arrays_2D {
    public static void main(String[] args) {
        int matrix[][]= {
                {2,4,6},
                {3,6,9},
                {4,8,12},
        };
        System.out.println(matrix[2][1]); //

        int jaggedArray[][]={
                {5,3,11,9},
                {4,1},
                {6},
        };
        System.out.println(jaggedArray[2][0]); //6
        System.out.println(jaggedArray[2][2]); //error- ArrayIndexOutOfBoundException
    }
}
