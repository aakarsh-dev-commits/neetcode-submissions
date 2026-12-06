class Solution {
    public String longestPalindrome(String s) {
        int rindex = 0;
        int rlength = 0;

        for (int i = 0; i < s.length(); i++) {
            int l = i;
            int r = i;
            while (l >= 0 && r < s.length()  && s.charAt(l) == s.charAt(r)) {
                if(r-l+1 > rlength) {
                    rindex = l;
                    rlength = r-l+1;
                }
                l--;
                r++;
            }

            l = i;
            r = i+1;
            while(l>=0 && r<s.length() && s.charAt(l) == s.charAt(r)) {
                if(r-l+1 > rlength) {
                    rindex=l;
                    rlength=r-l+1;
                }
                l--;
                r++;
            }

        }

        return s.substring(rindex , rindex+rlength);
    }
}
