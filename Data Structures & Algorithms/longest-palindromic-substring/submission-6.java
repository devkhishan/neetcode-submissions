class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        int res = 0;
        int[] indices = {0,0};
        for (int c = 0; c < n; c++) {
            int l = c, r = c;
            while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                if ((r-l+1) > res) {
                    res = r-l+1;
                    indices = new int[]{l, r};
                }
                l--;
                r++;
            }

            l = c; 
            r = c + 1;
            while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                if ((r-l+1) > res) {
                    res = r-l+1;
                    indices = new int[]{l, r};
                }    
                l--;
                r++;
            }

        }

        return s.substring(indices[0], indices[1]+1);
    }
}
