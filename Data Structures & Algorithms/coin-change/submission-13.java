class Solution {
    private int f(int ind, int[] nums, int target) {
        if (ind == 0) {
            return target % nums[ind] == 0 ? target / nums[ind] : (int)1e9;
        }

        int notTake = f(ind - 1, nums, target);
        
        int take = (int)1e9;
        if (nums[ind] <= target) {
            take = 1 + f(ind, nums, target - nums[ind]);
        }

        return Math.min(take, notTake);
    }
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int ans = f(n-1, coins, amount); 
        return ans >= (int)1e9 ? -1 : ans;
    }
}
