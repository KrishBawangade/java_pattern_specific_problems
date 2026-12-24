package prefix_sum;

import java.util.*;

public class ProductOfArrayExceptSelf {
    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;

        int[] res = new int[n];

        int prefix = 1;
        int suffix = 1;


        // calculate prefix and update result
        res[0] = prefix;
        for(int i=1; i<n; i++){
            prefix *= nums[i-1];
            res[i] = prefix;
        }

        // calculate suffix and update result
        for(int i = n-2; i>=0; i--){
            suffix *= nums[i+1];
            res[i] = res[i] * suffix;
        }

        return res;
    }

    public static void main(String[] args) {

        int[] nums = {1,2,3,4};

        System.out.println(Arrays.toString(productExceptSelf(nums)));
    }
}
