package kadanes_algorithm;

public class MaximumProductSubarray {

    public static int maxProduct(int[] nums) {
        int max = nums[0];
    
        int currMax = nums[0];
        int currMin = nums[0];

        for(int i=1; i<nums.length; i++){
            
            int num = nums[i];

            // negative number reverses the min and max
            // swap currMin and currMax
            if(num<0){
                int temp = currMax;
                currMax = currMin;
                currMin = temp;
            }

            currMax = Math.max(currMax * num, num);
            currMin = Math.min(currMin * num, num);

            max = Math.max(max, currMax);
        }
            

        return max;
    }

    public static void main(String[] args){
        int[] nums = {2,3,-2,4};

        System.out.println(maxProduct(nums));
    }
}
