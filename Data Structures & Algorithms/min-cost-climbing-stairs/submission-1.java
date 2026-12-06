class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length, a = 0, b = 0;
        for (int i = 2; i < n; i++) {
            int temp = b;
            b = Math.min(a + cost[i-2], b + cost[i-1]);
            
            a = temp;
        }
        // [0, 0, 1, 2, 2, 3, 3]

        // a = 0, b = 1

        return Math.min(a+cost[n-2],b+cost[n-1]);
    }
}
