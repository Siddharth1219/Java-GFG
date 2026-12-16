import java.util.Scanner;

public class MaxNoInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [] arry ={23,56,23,78,34,56,98,43};

        int max = arry[0];
        for(int i=0; i<arry.length; i++){
            if(arry[i]>max){
                max = arry[i];
            }
        }
        System.out.println("The maximum number in the array is: " + max);

    }
}
