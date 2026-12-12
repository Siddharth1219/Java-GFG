public class PassingArrayToMethods {
    public static void main(String[] args) {
        
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(arr[2]); // Output: 3
        change(arr);
        System.out.println(arr[2]); // Output: 99

    }
    public static void change(int[] arr) {
        arr[2] = 99;
    }
}