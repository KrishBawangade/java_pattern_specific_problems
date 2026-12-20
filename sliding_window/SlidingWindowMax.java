package sliding_window;

import java.util.*;

public class SlidingWindowMax {
    public static int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] maxWindow = new int[n - k + 1];

        int index = 0;

        Deque<Integer> deque = new ArrayDeque<>();

        for(int r = 0; r<n; r++){
            
            // remove expired indices
            while(!deque.isEmpty() && deque.peekFirst()<=r-k){
                deque.removeFirst();
            }

            // remove smaller elements
            while(!deque.isEmpty() && nums[deque.peekLast()] <= nums[r]){
                deque.removeLast();
            }

            // insert current index
            deque.addLast(r);

            // get the max element of the window
            if(r>=k-1){
                maxWindow[index] = nums[deque.peekFirst()];
                index++;
            }
        }

        return maxWindow;
    }

    public static void main(String[] args) {
        int[] nums = {1,3,-1,-3,5,3,6,7};
        int k = 3;

        System.out.println(Arrays.toString(maxSlidingWindow(nums, k)));
    }
}
