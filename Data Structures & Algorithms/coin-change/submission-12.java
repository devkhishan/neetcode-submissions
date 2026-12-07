class Solution {
    private int helper(int[] coins, int remaining, int[] memo) {
        // condition 
        if (remaining == 0) return 0;
        if (remaining < 0) return -1;
        if (memo[remaining] != -2) return memo[remaining];
        // operation
        int best = Integer.MAX_VALUE;
        for (int coin : coins) {
            int sub = helper(coins, remaining - coin, memo);
            if (sub >= 0) {
                best = Math.min(best, 1 + sub);
            }
        }

        return memo[remaining] = (best == Integer.MAX_VALUE) ? -1 : best;
    }
    public int coinChange(int[] coins, int amount) {
        int[] memo = new int[amount + 1];
        Arrays.fill(memo, -2);
        int ans = helper(coins, amount, memo);
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
