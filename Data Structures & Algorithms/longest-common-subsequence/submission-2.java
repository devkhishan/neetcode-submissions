class Solution {
    private int helper(int ind1, int ind2, String text1, String text2, int[][] memo) {
        // condition 
        if (ind1 == text1.length() || ind2 == text2.length()) {
            return 0;
        }

        if (memo[ind1][ind2] != -1) return memo[ind1][ind2];

        // operation 
        int take = 0, notTake = 0;
        if (text1.charAt(ind1) == text2.charAt(ind2)) {
            take = 1 + helper(ind1 + 1, ind2 + 1, text1, text2, memo);
        } else {
            notTake = Math.max(helper(ind1 + 1, ind2, text1, text2, memo),
                                helper(ind1, ind2 + 1, text1, text2, memo));
        }

        return memo[ind1][ind2] = Math.max(take, notTake);
    }
    public int longestCommonSubsequence(String text1, String text2) {
        int n1 = text1.length();
        int n2 = text2.length();
        // int ind1 = 0;
        // int ind2 = 0;

        // int[][] memo = new int[n1][n2];
        // for (int[] i : memo) Arrays.fill(i, -1);

        // return memo[0][0] = helper(ind1, ind2, text1, text2, memo);

        int[][] dp = new int[n1 + 1][n2 + 1];
        for (int c = 0; c <= n2; c++) dp[n1][c] = 0;
        for (int r = 0; r <= n1; r++) dp[r][n2] = 0;

        for (int ind1 = n1-1; ind1 >= 0; ind1--) {
            for (int ind2 = n2-1; ind2 >= 0; ind2--) {
                int take = 0, notTake = 0;
                if (text1.charAt(ind1) == text2.charAt(ind2)) {
                    take = 1 + dp[ind1 + 1][ind2 + 1];
                } else {
                    notTake = Math.max(dp[ind1 + 1][ind2], dp[ind1][ind2 + 1]);
                }
        
                dp[ind1][ind2] = Math.max(take, notTake);        
            }
        }

        return dp[0][0];
    }
}
