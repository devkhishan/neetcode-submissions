class Solution {
    public int maxProfit(int[] prices) {
        int res = 0;
        int l = 0;

        for (int r = 0; r < prices.length; r++) {
            if (prices[r] < prices[l]) l = r;
            res = Math.max(res, prices[r] - prices[l]);
        }

        return res;
    }
}
