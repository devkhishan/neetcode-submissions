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
        int[] dp = new int[n+1];
        dp[n] = 1;

        for (int i = n-1; i >= 0; i--) {
            if (s.charAt(i) == '0') {
                dp[i] = 0;
                continue;
            }

            int res = dp[i+1];
            if ((i + 1) < s.length() && ((s.charAt(i) - '0') * 10 + (s.charAt(i+1) - '0')) < 27) {
                res += dp[i+2];
            }

            dp[i] = res;
        }

        return dp[0];
    }
}
