package kadanes_algorithm;

public class MaximumSumCircularSubarray {
    public static int maxSubarraySumCircular(int[] nums) {
        int max = nums[0];
        int min = nums[0];

        int n = nums.length;

        int totalSum = nums[0];

        int currMax = nums[0];
        int currMin = nums[0];

        for(int i=1; i<n; i++){

            int num = nums[i];

            currMax = Math.max(currMax+num, num);
            currMin = Math.min(currMin+num, num);

            max = Math.max(max, currMax);
            min = Math.min(min, currMin);

            totalSum += num;
        }

        if(max<0){
            return max;
        }

        return Math.max(max, totalSum - min);
    }

    public static void main(String[] args) {
        int[] nums = {6,9,-3};

        System.out.println(maxSubarraySumCircular(nums));
    }
}
