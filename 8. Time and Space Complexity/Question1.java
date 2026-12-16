// Given an array of size n+1 consisting of integers from 1 to n. One of the elements is duplicate in the array. Find the duplicate element in O(n) time and O(1) space complexity.


public class Question1 {
    public static void main(String[] args) {
        // System.out.println("Find the duplicate element in an array of size n+1 consisting of integers from 1 to n.");
        int[] arr = {1, 3, 4, 2, 2};
        
        for(int i = 0; i<arr.length; i++){
            for(int j = i+1; j<arr.length; j++){
                if(arr[i] == arr[j]){
                    System.out.println("Duplicate element: " + arr[i]);
                }
            }
        }}
}