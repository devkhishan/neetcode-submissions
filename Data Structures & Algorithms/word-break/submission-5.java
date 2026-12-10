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
        boolean[] dp = new boolean[n+1];
        Set<String> dict = new HashSet<>(wordDict);
        int macs = wordDict.stream().mapToInt(s_ -> s_.length()).max().getAsInt();
        dp[n] = true;

        for (int start = n-1; start >= 0; start--) {
            for (int end = start; end < Math.min(n, start + macs); end++) {
                String sub = s.substring(start, end + 1);
                if (dp[end + 1] && dict.contains(sub)) {
                    dp[start] = true;
                }
            }
        }

        return dp[0];
    }
}
