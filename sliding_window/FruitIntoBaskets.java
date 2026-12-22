package sliding_window;

import java.util.*;

public class FruitIntoBaskets {

    public static int totalFruit(int[] fruits) {
        int max = 0;

        int l =0;
        
        Map<Integer, Integer> map = new HashMap<>();

        for(int r=0; r<fruits.length; r++){
            map.put(fruits[r], map.getOrDefault(fruits[r], 0)+1);

            while(map.size()>2){
                map.put(fruits[l], map.get(fruits[l])-1);

                if(map.get(fruits[l]) == 0){
                    map.remove(fruits[l]);
                }

                l++;
            }

            max = Math.max(max, r-l+1);
        }

        return max;
    }

    public static void main(String[] args) {
        int[] fruits = {1,2,3,2,2};

        System.out.println(totalFruit(fruits));
    }
}
