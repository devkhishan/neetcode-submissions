class Solution {
    private int f(int ind, int[] nums, int target, int[][] memo) {
        if (ind == 0) {
            return target % nums[ind] == 0 ? target / nums[ind] : (int)1e9;
        }

        if (memo[ind][target] != -1) return memo[ind][target];

        int notTake = f(ind - 1, nums, target, memo);
        
        int take = (int)1e9;
        if (nums[ind] <= target) {
            take = 1 + f(ind, nums, target - nums[ind], memo);
        }

        return memo[ind][target] = Math.min(take, notTake);
    }
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;

        int[] prev = new int[amount + 1];
        int[] curr = new int[amount + 1];

        for (int t = 0; t <= amount; t++) {
            if (t % coins[0] == 0) prev[t] = t / coins[0];
            else prev[t] = (int)1e9;
        }

        for (int ind = 1; ind < n; ind++) {
            for (int t = 0; t <= amount; t++) {
                int notTake = prev[t];
                int take = (int)1e9;
                if (coins[ind] <= t) take = 1 + curr[t - coins[ind]];
                curr[t] = Math.min(take, notTake);
            }
            prev = curr;
        }

        return prev[amount] >= (int)1e9 ? -1 : prev[amount];
    }
}
