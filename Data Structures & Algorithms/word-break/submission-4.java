class Solution {
    private boolean isBreakable(int start, String s, Set<String> wordDict, Boolean[] memo) {
        // condition
        if (start == s.length()) return true;

        if (memo[start] != null) return memo[start];

        // operation
        for (int end = start; end < s.length(); end++) {
            String sub = s.substring(start, end + 1);
            if (wordDict.contains(sub) && isBreakable(end + 1, s, wordDict, memo)) {
                return memo[start] = true;
            }
        }

        return memo[start] = false;
    }
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        Boolean[] dp = new Boolean[n+1];
        dp[n] = true;
        outerloop:
        for (int start = n-1; start >= 0; start--) {
            for (int end = start; end < n; end++) {
                String sub = s.substring(start, end + 1);
                if (wordDict.contains(sub) && dp[end + 1]) {
                    dp[start] = true;
                    continue outerloop;
                }
            }
            dp[start] = false;
        }

        return dp[0];
    }
}
