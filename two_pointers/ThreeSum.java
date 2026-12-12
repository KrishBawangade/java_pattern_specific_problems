package two_pointers;

import java.util.*;

public class ThreeSum {
    public static List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        List<List<Integer>> triplets = new ArrayList<>();

        for (int i = 0; i < n - 2; i++) {

            // skip first duplicate
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int j = i + 1;
            int k = n - 1;

            while (j < k) {

                int sum = nums[i] + nums[j] + nums[k];

                if (sum == 0) {
                    triplets.add(new ArrayList<>(Arrays.asList(nums[i], nums[j], nums[k])));
                    j++;
                    k--;

                    // skip second duplicate
                    while (j < k && nums[j] == nums[j - 1]) {
                        j++;
                    }

                    // skip third duplicate
                    while (j < k && nums[k] == nums[k + 1]) {
                        k--;
                    }
                    
                } else if (sum > 0) {
                    k--;

                    
                } else {
                    j++;
                }
            }

        }

        return triplets;
    }

    public static void main(String[] args) {
        int[] nums = { -1, 0, 1, 2, -1, -4 };

        System.out.println(threeSum(nums));
    }
}
