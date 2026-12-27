package kadanes_algorithm;

public class MaxAbsoluteSum {
    public static int maxAbsoluteSum(int[] nums) {

        int max = 0;
        
        int currMax = 0;
        int currMin = 0;

        for(int num: nums){
            currMax = Math.max(currMax+num, num);
            currMin = Math.min(currMin+num, num);

            max = Math.max(max, Math.max(Math.abs(currMax), Math.abs(currMin)));
        }

        return max;
    }

    public static void main(String[] args) {
        int[] nums = {2,-5,1,-4,3,-2};

        System.out.println(maxAbsoluteSum(nums));
    }
}
