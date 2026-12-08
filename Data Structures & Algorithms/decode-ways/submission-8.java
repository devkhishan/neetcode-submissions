class Solution {
    private int dfs(int i, String s, int[] memo) {
        if (i == s.length()) return 1;
        if (s.charAt(i) == '0') return 0;

        if (memo[i] != -1) return memo[i];

        int res = dfs(i+1,s, memo);
        if ((i + 1) < s.length() && ((s.charAt(i) - '0') * 10 + (s.charAt(i+1) - '0')) < 27) {
            res += dfs(i + 2, s, memo);
        }

        return memo[i] = res;
    }
    public int numDecodings(String s) {
        int n = s.length();
        int next1 = 1, next2 = 0;

        for (int i = n-1; i >= 0; i--) {
            int cur = 0;
           
            if (s.charAt(i) != '0') {
                cur = next1;
                if ((i + 1) < s.length() && ((s.charAt(i) - '0') * 10 + (s.charAt(i+1) - '0')) < 27) {
                    cur += next2;
                }
            }
            next2 = next1;
            next1 = cur;
        }

        return next1;
    }
}
