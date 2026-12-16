public class Segreagates0and1s {
    public static void main(String[] args) {
        int [] arr = {0, 1, 0, 1, 1, 0, 0, 1};
        int numberofzeroes = 0;
        for(int sidd : arr){
            if(sidd == 0){
                numberofzeroes++;
            }
        }
        for(int i = 0; i < numberofzeroes; i++){
            arr[i] = 0;
        }
        for(int i = numberofzeroes; i < arr.length; i++){
            arr[i] = 1;
        }
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
