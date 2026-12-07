class Solution {
    private int recursion(int ind, int[] coins, int target) {
        // condition 
        if (ind == 0) {
            if (target % coins[ind] == 0) {
                return target / coins[ind];
            } else {
                return (int) 1e9;
            }
        }

        // operation
        int take = Integer.MAX_VALUE;
        if (coins[ind] <= target) {
            take = 1 + recursion(ind, coins, target - coins[ind]);
        }

        int notTake = recursion(ind - 1, coins, target);

        return Math.min(take, notTake);
    }
    public int coinChange(int[] coins, int amount) {
        int ans = recursion(coins.length - 1, coins, amount);
        return ans >= (int)1e9 ? -1 : ans;
    }
}
