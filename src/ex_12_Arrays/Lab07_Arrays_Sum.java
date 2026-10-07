package ex_12_Arrays;

public class Lab07_Arrays_Sum {
    public static void main(String[] args) {
        int numbers[]={20,35,41,56,68};
        int sum=0;
//        for (int i = 0; i <numbers.length ; i++) {
//            sum=sum+numbers[i];
//        }
        System.out.println(sum);

        System.out.println("--- for each loop ---");
        for(int n: numbers){
           sum = sum + n;
        }
        System.out.println(sum);

    }
}
