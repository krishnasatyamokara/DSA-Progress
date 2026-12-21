class Solution {
    public boolean canPartition(int[] nums) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        if (totalSum % 2 != 0) {
            return false;
        }

        int target = totalSum / 2;
        int n = nums.length;
        boolean[][] dp = new boolean[n][target + 1];

        // Base case 1: target == 0 is always achievable (pick empty subset)
        for (int i = 0; i < n; i++) {
            dp[i][0] = true;
        }

        // Base case 2: at index 0, only nums[0] can form a non-zero target
        if (nums[0] <= target) {
            dp[0][nums[0]] = true;
        }

        // Fill the DP table bottom-up
        for (int index = 1; index < n; index++) {
            for (int t = 1; t <= target; t++) {
                boolean notTake = dp[index - 1][t];
                boolean take = false;
                if (nums[index] <= t) {
                    take = dp[index - 1][t - nums[index]];
                }
                dp[index][t] = take || notTake;
            }
        }

        return dp[n - 1][target];
    }
}
