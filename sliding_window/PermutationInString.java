package sliding_window;

import java.util.HashMap;
import java.util.Map;

public class PermutationInString {

    public static boolean checkInclusion(String s1, String s2) {

        if (s1.length() > s2.length()) {
            return false;
        }

        Map<Character, Integer> freqMap = new HashMap<>();

        // generate frequency map
        for (char ch : s1.toCharArray()) {
            freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
        }

        int l = 0;
        int r = 0;
        int count = s1.length();

        while (r < s2.length()) {

            char ch = s2.charAt(r);

            if (freqMap.containsKey(ch)) {

                if (freqMap.get(ch) > 0) {
                    count--;
                }

                freqMap.put(ch, freqMap.get(ch) - 1);
            }

            r++;

            // Window size exceeds s1.length()
            if (r - l > s1.length()) {

                char leftChar = s2.charAt(l);

                if (freqMap.containsKey(leftChar)) {

                    freqMap.put(leftChar, freqMap.get(leftChar) + 1);

                    if (freqMap.get(leftChar) > 0) {
                        count++;
                    }
                }

                l++;
            }

            // Found a permutation
            if (count == 0) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        String s1 = "ab";
        String s2 = "eidbaooo";

        System.out.println(checkInclusion(s1, s2));
    }
}
