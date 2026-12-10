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
        Boolean[] memo = new Boolean[s.length()];
        return isBreakable(0, s, new HashSet<>(wordDict), memo);       
    }
}
