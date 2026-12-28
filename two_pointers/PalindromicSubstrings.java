package two_pointers;

public class PalindromicSubstrings {

    public static int countSubstrings(String s) {
        int count= 0;

        for(int i=0; i<s.length(); i++){
            int oddLen = expand(s, i, i);

            int evenLen = expand(s, i, i+1);

            count+= (oddLen+evenLen);
        }

        return count;
    }

    private static int expand(String s, int l, int r){
        int count = 0;

        while(l>=0 && r<s.length() && s.charAt(l) == s.charAt(r)){
            count++;
            l--;
            r++;
        }

        return count;
    }

    public static void main(String[] args){
        String s = "aaa";

        System.out.println(countSubstrings(s));
    }
}
