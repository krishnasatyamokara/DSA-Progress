// class Solution {
//     public int maxProfit(int[] prices) {
//         int n = prices.length;
//         int[][] dp = new int[n + 2][2];

//         for (int index = n - 1; index >= 0; index--) {
//             // 1. Allowed to buy (buy == 1)
//             dp[index][1] = Math.max(
//                 -prices[index] + dp[index + 1][0], 
//                 dp[index + 1][1]                   
//             );

//             // 2. Allowed to sell (buy == 0)
//             dp[index][0] = Math.max(
//                 prices[index] + dp[index + 2][1],  
//                 dp[index + 1][0]                   
//             );
//         }

//         return dp[0][1];
//     }
// }


class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[] curr = new int[2];
        int[] ahead1 = new int[2]; // Represents index + 1
        int[] ahead2 = new int[2]; // Represents index + 2

        for (int index = n - 1; index >= 0; index--) {
            // Buy state (buy == 1)
            curr[1] = Math.max(
                -prices[index] + ahead1[0],
                ahead1[1]
            );

            // Sell state (buy == 0) -> jumps to ahead2[1]
            curr[0] = Math.max(
                prices[index] + ahead2[1],
                ahead1[0]
            );

            // Shift pointers backward for the next iteration (index - 1)
            ahead2 = ahead1.clone();
            ahead1 = curr.clone();
        }

        return ahead1[1];
    }
}
