class Solution {
    private int f(int ind, int[] nums, int prev, int[][] memo) {
        if (ind == nums.length) return 0;
        if (prev != -1 && memo[ind][prev] != -1) return memo[ind][prev];
        // take 
        int take = 0;
        if (prev == -1 || nums[ind] > nums[prev]) {
            take = 1 + f(ind + 1, nums, ind, memo);
        }

        // notTake
        int notTake = f(ind + 1, nums, prev, memo);
        
        return (prev != -1) ? memo[ind][prev] = Math.max(take, notTake) : Math.max(take, notTake);
    }
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[][] memo = new int[n][n];
        for(int[] i : memo) Arrays.fill(i, -1);
        return f(0, nums, -1, memo);
    }
}
