public class PrintSecondMaxElementArray {
    public static void main(String[] args) {
        int [] arr = {23,56,23,78,34,56,98,43};

        int max = arr[0];
        int secondMax = Integer.MIN_VALUE;

        for(int i=0; i<arr.length; i++){
            if(arr[i] > max){
                secondMax = max;
                max = arr[i];
            } else if(arr[i] > secondMax && arr[i] != max){
                secondMax = arr[i];
            }
        }

        if(secondMax == Integer.MIN_VALUE){
            System.out.println("There is no second maximum element in the array.");
        } else {
            System.out.println("The second maximum number in the array is: " + secondMax);
        }
    }
}
