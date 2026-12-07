

class Solution {
    private static final int INF = (int) 1e9;

    public int coinChange(int[] coins, int amount) {
        int ans = helper(0, coins, amount);
        return ans >= INF ? -1 : ans;
    }

    private int helper(int start, int[] coins, int remaining) {
        if (remaining == 0) return 0;
        if (start == coins.length) return INF;
  

        int best = INF;

        if (coins[start] <= remaining) {
            int sub = helper(start, coins, remaining - coins[start]);
            if (sub < INF) best = Math.min(best, sub + 1);
        }
        best = Math.min(best, helper(start + 1, coins, remaining));

        return  best;
    }
}