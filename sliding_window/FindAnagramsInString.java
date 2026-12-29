package sliding_window;

import java.util.*;

public class FindAnagramsInString {

    public static List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();

        if (s.length() < p.length()) {
            return result;
        }

        Map<Character, Integer> freqMap = new HashMap<>();

        // generate frequency map
        for (char ch : p.toCharArray()) {
            freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
        }

        int l = 0;
        int r = 0;
        int count = p.length();

        while (r < s.length()) {

            char ch = s.charAt(r);

            if (freqMap.containsKey(ch)) {

                if (freqMap.get(ch) > 0) {
                    count--;
                }

                freqMap.put(ch, freqMap.get(ch) - 1);
            }

            r++;

            // Window size exceeds p.length()
            if (r - l > p.length()) {

                char leftChar = s.charAt(l);

                if (freqMap.containsKey(leftChar)) {

                    freqMap.put(leftChar, freqMap.get(leftChar) + 1);

                    if (freqMap.get(leftChar) > 0) {
                        count++;
                    }
                }

                l++;
            }

            // Found an anagram
            if (count == 0) {
                result.add(l);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        String s = "cbaebabacd";
        String p = "abc";

        System.out.println(findAnagrams(s, p));
    }
}
