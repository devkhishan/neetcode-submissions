class Solution {
    private int helper(int ind, int[] prices, int canBuy, int[][] memo) {
        // condition 
        if (ind >= prices.length) {
            return 0;
        }

        if (memo[ind][canBuy] != -1) return memo[ind][canBuy];

        // operation
        int buy = 0;
        int notBuy = 0;
        if (canBuy == 1) {
            buy = -prices[ind] + helper(ind + 1, prices, 0, memo);
            notBuy = helper(ind + 1, prices, 1, memo);
        } 

        int totBuy = Math.max(buy, notBuy);

        // sell
        int sell = 0;
        int notSell = 0;
        if (canBuy == 0) {
            sell = prices[ind] + helper(ind + 2, prices, 1, memo);
            notSell = helper(ind + 1, prices, 0, memo);
        }

        int totSell = Math.max(sell, notSell);

        return memo[ind][canBuy] = Math.max(totBuy, totSell);
    }
    public int maxProfit(int[] prices) {
        int[][] memo = new int[prices.length][2];
        for (int[] i : memo) Arrays.fill(i, -1);
        return memo[0][1] = helper(0, prices, 1, memo);
        
    }
}
