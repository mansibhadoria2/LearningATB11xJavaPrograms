package ex_12_Arrays;

public class Lab09_Arrays_Nested_Loop {
    public static void main(String[] args) {
        int matrix[][]={ {4,9,1},{2,2,7},{5,0,3} };
        for (int i = 0; i < matrix.length; i++) {  //it will traverse the Rows from 0 to 2
            for (int j = 0; j < matrix[i].length ; j++) { // it will traverse the Columns of each row
                System.out.print(matrix[i][j]+ " ");
            }
            System.out.println();
        }
    }
}
