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
        int[][] memo = new int[n][amount + 1];
        for (int[] i : memo) Arrays.fill(i, -1);
        int ans = f(n-1, coins, amount, memo); 
        return ans >= (int)1e9 ? -1 : ans;
    }
}
