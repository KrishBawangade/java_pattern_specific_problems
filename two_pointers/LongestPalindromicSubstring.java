package two_pointers;

public class LongestPalindromicSubstring {

    public static String longestPalindrome(String s) {
        int maxi = 0;

        int maxLen = 1;

        for(int i=0; i<s.length(); i++){

            int oddLen = expand(s, i, i);

            int evenLen = expand(s, i, i+1);

            int len = Math.max(oddLen, evenLen);

            if(len>maxLen){
                maxi = i;
                maxLen = len;
            }
        }

        int start = maxi - (maxLen-1)/2;
        int end = maxi + maxLen/2;

        return s.substring(start, end+1);
    }

    private static int expand(String s, int l, int r){
        
        while(l>=0 && r<s.length() && s.charAt(l) == s.charAt(r)){
            l--;
            r++;
        }

        return r-l-1;
    }

    public static void main(String[] args){
        String s = "aabacaa";

        System.out.println(longestPalindrome(s));
    }
}
