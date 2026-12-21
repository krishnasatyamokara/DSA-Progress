import java.util.Arrays;

class Solution {
    public int coinChange(int[] coins, int amount) {
        int INF = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int coin : coins) {
            for (int t = coin; t <= amount; t++) {
                dp[t] = Math.min(dp[t], 1 + dp[t - coin]);
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }
}
