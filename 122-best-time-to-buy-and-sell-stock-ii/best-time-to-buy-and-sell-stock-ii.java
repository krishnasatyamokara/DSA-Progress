// greedy approach
// class Solution {
//     public int maxProfit(int[] prices) {
//         int profit = 0;

//         for (int i = 1; i < prices.length; i++) {
//             if (prices[i] > prices[i - 1]) {
//                 profit += prices[i] - prices[i - 1];
//             }
//         }

//         return profit;
//     }
// }


// dp withoutn space optimization
// class Solution {
//     public int maxProfit(int[] prices) {

//         int n = prices.length;

//         int[][] dp = new int[n][2];

//         // Base condition
//         dp[0][0] = 0;           // Not holding stock
//         dp[0][1] = -prices[0];  // Holding stock

//         for (int i = 1; i < n; i++) {

//             // Not holding a stock
//             dp[i][0] = Math.max(
//                 dp[i - 1][0],
//                 dp[i - 1][1] + prices[i]
//             );

//             // Holding a stock
//             dp[i][1] = Math.max(
//                 dp[i - 1][1],
//                 dp[i - 1][0] - prices[i]
//             );
//         }

//         return dp[n - 1][0];
//     }
// }




class Solution {
    public int maxProfit(int[] prices) {

        int[] prev = new int[2];
        int[] curr = new int[2];

        prev[0] = 0;
        prev[1] = -prices[0];

        for (int i = 1; i < prices.length; i++) {

            curr[0] = Math.max(
                prev[0],
                prev[1] + prices[i]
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

