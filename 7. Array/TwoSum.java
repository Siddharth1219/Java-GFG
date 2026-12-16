public class TwoSum {
    public static void main(String[] args) {
        int[] nums ={2,7,11,15,-34,6,-3,-7,34,-54,23};
        int target = -1;

        for(int i=0; i<nums.length; i++){
            for(int j=i+1; j<nums.length; j++){
                if(nums[i]+nums[j]==target){
                    System.out.println("The two numbers are: " + nums[i] + " and " + nums[j]);
                }
            }
        }
    }
}
