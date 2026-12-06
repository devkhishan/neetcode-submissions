class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length, a = 0, b = 0;
        for (int i = 2; i < n; i++) b = Math.min(a + cost[i-2], (a=b) + cost[i-1]);
        return Math.min(a+cost[n-2],b+cost[n-1]);
    }
}
