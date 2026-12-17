class Solution {
    public int maxProfit(int[] prices, int fee) {
        int[] prev = new int[2];
        int[] curr = new int[2];

        prev[0] = 0;
        prev[1] = -prices[0];

        for (int i = 1; i < prices.length; i++) {

            curr[0] = Math.max(
                prev[0],
                prev[1] + prices[i]-fee
            );

            curr[1] = Math.max(
                prev[1],
                prev[0] - prices[i]
            );

            prev[0] = curr[0];
            prev[1] = curr[1];
        }

        return prev[0];
    }
}