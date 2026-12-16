import java.util.Arrays;

public class SortAArrayBuiltIn {
    public static void main(String[] args) {

        //sort - ascending order
        int[] arr = {2,5,3,-5,1,8,-2,4545,-45};
        print(arr);
        Arrays.sort(arr);
        print(arr);
    }
    public static void print(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
