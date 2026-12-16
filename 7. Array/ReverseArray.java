public class ReverseArray {
    public static void main(String[] args) {
        int[] arr = {34,56,23,8,45,98,32};
        for(int sidd : arr){
            System.out.print(sidd + " ");
        }


        System.out.println("Reversed Array: ");
        int n = arr.length;
        int i = 0, j = n - 1;      // when we use i = 3 and j = 6 to swap the part of the array then the output will be 34 56 23 32 98 45 8 this is two pointers technique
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
