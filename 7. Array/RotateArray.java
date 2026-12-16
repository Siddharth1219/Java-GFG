public class RotateArray {
    public static void main(String[] args) {
        System.out.println("Original Array: ");
        int[] arr = {34,56,23,8,45,98,32};
        for(int sidd : arr){
            System.out.print(sidd + " ");
        }
        System.out.println();

        System.out.println("Reverse Array: ");
        int n = arr.length;
        
        // first rotate the array by reversing the whole array
        int i = 0, j = n - 1;
        while(i <j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for(int sidd : arr){
            System.out.print(sidd + " ");
        }

        System.out.println();

        System.out.println("Rotate Array: ");
        // then reverse the first 3 numbers using pointers technique
        i = 0;
        j = 2;
        while(i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }


        // then reverse the last 4 numbers using pointers technique0
        i = 3;
        j = n - 1;
        while(i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for(int sidd : arr){
            System.out.print(sidd + " ");
        }
    }
}
