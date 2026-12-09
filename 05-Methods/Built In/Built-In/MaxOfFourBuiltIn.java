import java.util.Scanner;

public class MaxOfFourBuiltIn {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter four numbers: ");
        double num1 = sc.nextDouble();
        double num2 = sc.nextDouble();
        double num3 = sc.nextDouble();
        double num4 = sc.nextDouble();
        double max = Math.max(Math.max(num1, num2), Math.max(num3, num4));
        System.out.println("The maximum of the four numbers is: " + max);
    }
}
