import java.util.Arrays;

public class Merge2SortedArrays {
    public static void main(String[] args) {
        int arr1[] = {1, 2, 3, 5, 5, 7};
        int arr2[] = {2, 4, 6, 8, 10};

        int n1 = arr1.length;
        int n2 = arr2.length;

        int mergedArray[] = new int[n1 + n2];

        int i = 0, j = 0, k = 0;

        // compare both arrays and pick the smaller element
        while (i < n1 && j < n2) {
            if (arr1[i] < arr2[j]) {
                mergedArray[k++] = arr1[i++];
            } else {
                mergedArray[k++] = arr2[j++];
            }
        }

        // copy leftover elements of arr1
        while (i < n1) {
            mergedArray[k++] = arr1[i++];
        }

        // copy leftover elements of arr2
        while (j < n2) {
            mergedArray[k++] = arr2[j++];
        }

        System.out.println(Arrays.toString(mergedArray));
    }
}