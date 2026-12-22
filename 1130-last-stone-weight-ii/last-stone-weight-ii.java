class Solution {
    public int lastStoneWeightII(int[] stones) {
        int n = stones.length;
        int totSum = 0;
        
        for (int i : stones) {
            totSum += i;
        }

        int target = totSum / 2;
        int[][] dp = new int[n][target + 1]; // Default 0s (no -1 fill needed)

        for (int t = stones[0]; t <= target; t++) {
            dp[0][t] = stones[0];
        }

        for (int i = 1; i < n; i++) {
            for (int t = 0; t <= target; t++) {
                int notPick = dp[i - 1][t];
                int pick = 0;
                if (stones[i] <= t) {
                    pick = stones[i] + dp[i - 1][t - stones[i]];
                }
                dp[i][t] = Math.max(pick, notPick);
            }
        }

        int max = dp[n - 1][target];
        return totSum - 2 * max;
    }
}
