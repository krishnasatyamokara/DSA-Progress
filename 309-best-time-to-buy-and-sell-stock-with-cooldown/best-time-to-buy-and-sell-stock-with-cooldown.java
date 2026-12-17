class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        // Size n + 2 to safely handle (index + 2) when index = n - 1
        int[][] dp = new int[n + 2][2];

        for (int index = n - 1; index >= 0; index--) {
            // 1. Allowed to buy (buy == 1)
            dp[index][1] = Math.max(
                -prices[index] + dp[index + 1][0], // Buy today -> move to index + 1
                dp[index + 1][1]                   // Skip today -> move to index + 1
            );

            // 2. Allowed to sell (buy == 0)
            dp[index][0] = Math.max(
                prices[index] + dp[index + 2][1],  // Sell today -> skip cooldown day (index + 2)
                dp[index + 1][0]                   // Skip today -> move to index + 1
            );
        }

        return dp[0][1];
    }
}
