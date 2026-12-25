package kadanes_algorithm;

public class MaximumSubarray {
    public static int maxSubArray(int[] nums) {
        int max = nums[0];
        int currSum = nums[0];

        for(int i=1; i<nums.length; i++){
            currSum += nums[i];
            
            currSum = Math.max(currSum, nums[i]);

            max = Math.max(max, currSum);
        }

        return max;
    }

    public static void main(String[] args) {
        int[] nums = {-2,1,-3,4,-1,2,1,-5,4};

        System.out.println(maxSubArray(nums));
    }
}
