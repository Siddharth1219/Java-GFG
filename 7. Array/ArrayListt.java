import java.util.ArrayList;

public class ArrayListt{
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(56);
        arr.add(0);
        arr.add(18);
        arr.add(45);
        arr.add(63);

        System.out.println(arr.get(3));  //not used this arr[3] because arraylist is not an array

        arr.set(3,50);  //set method is used to change the value of an index

        System.out.println("Value at index 3 after setting: " + arr.get(3));

        System.out.println(arr);

        int n = arr.size();  //size method is used to get the size of the arraylist

        for(int i=0; i<n; i++){
            System.out.print(arr.get(i) + " ");
        }
        System.out.println();

        System.out.println("Using for-each loop:");
        for(int ele : arr){  //for each loop is used to iterate through the arraylist
            System.out.print(ele + " ");
        }
    }
}