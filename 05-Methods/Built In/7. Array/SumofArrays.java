import java.util.Scanner;

public class SumofArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arry = new int[5];
        System.out.println("Enter the elements of the array: ");
        for(int i=0; i<arry.length; i++){
            arry[i] = sc.nextInt();
        }

        int sum = 0;
        int product = 1;
        for(int i=0; i<arry.length; i++){
            sum = sum + arry[i];
            product = product * arry[i];
        }
        System.out.println("The sum of the elements in the array is: " + sum);
        System.out.println("The product of the elements in the array is: " + product);
    }
}
