package sliding_window;

import java.util.*;

public class SubarraysKDifferentIntegers {

    private static int atMostK(int[] nums, int k){
        int n = nums.length;
        int l = 0;

        int count = 0;

        Map<Integer, Integer> map = new HashMap<>();

        for(int r=0; r<n; r++){
            map.put(nums[r], map.getOrDefault(nums[r], 0)+1);

            while(map.size() > k){
                map.put(nums[l], map.get(nums[l])-1);

                if(map.get(nums[l]) == 0){
                    map.remove(nums[l]);
                }

                l++;
            }

            count += (r-l+1);
        }

        return count;
    }

    public static int subarraysWithKDistinct(int[] nums, int k) {
        return atMostK(nums, k) - atMostK(nums, k-1);
    }

    public static void main(String[] args) {
        int[] nums = {1,2,1,2,3};
        int k = 2;

        System.out.println(subarraysWithKDistinct(nums, k));
    }
}
