
// class Solution {

//     int solve(int index, int buy, int[] prices, int limit) {

//         if (index == prices.length || limit == 0)
//             return 0;

//         int profit = 0;

//         if (buy == 1) {

//             int Buy = -prices[index] +
//                       solve(index + 1, 0, prices, limit);

//             int skip = solve(index + 1, 1, prices, limit);

//             profit = Math.max(Buy, skip);
//         }
//         else {

//             int sell = prices[index] +
//                        solve(index + 1, 1, prices, limit - 1);

//             int skip = solve(index + 1, 0, prices, limit);

//             profit = Math.max(sell, skip);
//         }

//         return profit;
//     }

//     public int maxProfit(int[] prices) {
//         return solve(0, 1, prices, 2);
//     }
// }


// memoization
// class Solution {

//     int solveMem(int index, int buy, int[] prices,
//                  int limit, int[][][] dp) {

//         if (index == prices.length || limit == 0)
//             return 0;

//         if (dp[index][buy][limit] != -1)
//             return dp[index][buy][limit];

//         int profit = 0;

//         if (buy == 1) {

//             int Buy = -prices[index] +
//                       solveMem(index + 1, 0, prices, limit, dp);

//             int skip = solveMem(index + 1, 1, prices, limit, dp);

//             profit = Math.max(Buy, skip);
//         }
//         else {

//             int sell = prices[index] +
//                        solveMem(index + 1, 1, prices, limit - 1, dp);

//             int skip = solveMem(index + 1, 0, prices, limit, dp);

//             profit = Math.max(sell, skip);
//         }

//         return dp[index][buy][limit] = profit;
//     }

//     public int maxProfit(int[] prices) {

//         int n = prices.length;

//         int[][][] dp = new int[n][2][3];

//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < 2; j++) {
//                 Arrays.fill(dp[i][j], -1);
//             }
//         }

//         return solveMem(0, 1, prices, 2, dp);
//     }
// }


// tabulation
// class Solution {

//     public int maxProfit(int[] prices) {

//         int n = prices.length;

//         int[][][] dp = new int[n + 1][2][3];

//         for (int index = n - 1; index >= 0; index--) {

//             for (int buy = 0; buy <= 1; buy++) {

//                 for (int limit = 1; limit <= 2; limit++) {

//                     int profit = 0;

//                     if (buy == 1) {

//                         int Buy = -prices[index] +
//                                   dp[index + 1][0][limit];

//                         int skip = dp[index + 1][1][limit];

//                         profit = Math.max(Buy, skip);
//                     }
//                     else {

//                         int sell = prices[index] +
//                                    dp[index + 1][1][limit - 1];

//                         int skip = dp[index + 1][0][limit];

//                         profit = Math.max(sell, skip);
//                     }

//                     dp[index][buy][limit] = profit;
//                 }
//             }
//         }

//         return dp[0][1][2];
//     }
// }


// space optimization

class Solution {

    public int maxProfit(int[] prices) {

        int n = prices.length;

        int[][] curr = new int[2][3];
        int[][] next = new int[2][3];

        for (int index = n - 1; index >= 0; index--) {

            for (int buy = 0; buy <= 1; buy++) {

                for (int limit = 1; limit <= 2; limit++) {

                    int profit = 0;

                    if (buy == 1) {

                        int Buy = -prices[index] +
                                  next[0][limit];

                        int skip = next[1][limit];

                        profit = Math.max(Buy, skip);
                    }
                    else {

                        int sell = prices[index] +
                                   next[1][limit - 1];

                        int skip = next[0][limit];

                        profit = Math.max(sell, skip);
                    }

                    curr[buy][limit] = profit;
                }
            }

            // Update next with current
            for (int buy = 0; buy <= 1; buy++) {
                for (int limit = 0; limit <= 2; limit++) {
                    next[buy][limit] = curr[buy][limit];
                }
            }
        }

        return next[1][2];
    }
}
