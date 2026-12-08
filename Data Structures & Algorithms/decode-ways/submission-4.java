class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        int a = 1, b = 0;
        for (int i = n-1; i > -1; i--) {
            if (s.charAt(i) == '0') {
                b = a;
                a = 0;
            } else if ((i+1) < n && ((s.charAt(i) - '0') * 10 + (s.charAt(i+1) - '0') < 27)) {
                a = b + (b=a);
            } else {
                b = a;
            }
        }
        
        return a;
    }
}
