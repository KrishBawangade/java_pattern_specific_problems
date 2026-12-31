package sliding_window;

import java.util.*;

public class MinimumWindowSubstring {

    public static String minWindow(String s, String t) {

        if(t.length()>s.length()){
            return "";
        }

        int minLen = Integer.MAX_VALUE;
        String minString = "";
        
        Map<Character, Integer> map = new HashMap<>();

        // generate frequency map for characters of string t
        for(char ch: t.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        int count = t.length();

        int l =0;
        int r= 0;

        while(r<s.length()){
            char ch = s.charAt(r);

            if(map.containsKey(ch)){

                if(map.get(ch)>0){
                    count--;
                }

                map.put(ch, map.get(ch)-1);
            }

            while(count == 0 && l<=r){
                char leftChar = s.charAt(l);

                int len = r-l+1;
                if(len < minLen){
                    minString = s.substring(l,r+1);
                    minLen = len;
                }

                if(map.containsKey(leftChar)){

                    map.put(leftChar, map.get(leftChar) + 1);

                    if(map.get(leftChar)>0){
                        count++;
                    }
                }

                l++;
            }

            r++;
        }


        return minString;
    }

    public static void main(String[] args){
        String s = "ADOBECODEBANC";
        String t = "ABC";

        System.out.println(minWindow(s, t));
    }
}
