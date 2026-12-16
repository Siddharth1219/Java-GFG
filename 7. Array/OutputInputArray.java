import java.util.Scanner;

public class OutputInputArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] array={23,56,23,78,34,56,98,43};

        System.out.println(array.length);
    
        for(int i=0; i<array.length; i++){
            System.out.println(array[i]+" ");
        }




        // Input from Users
        int[] arr = new int[5];
        System.out.println("Enter the elements of the array: ");
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }

    
        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }

    }
}
