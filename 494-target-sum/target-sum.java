import java.util.Arrays;

class Solution {
    public int calculate(int idx, int[] nums, int target, int[][] dp) {
        // Base case: reached index 0
        if (idx == 0) {
            if (target == 0 && nums[0] == 0) return 2;
            if (target == 0 || target == nums[0]) return 1;
            return 0;
        }

        if (dp[idx][target] != -1) return dp[idx][target];

        int notPick = calculate(idx - 1, nums, target, dp);
        int pick = 0;
        if (nums[idx] <= target) {
            pick = calculate(idx - 1, nums, target - nums[idx], dp);
        }

        return dp[idx][target] = notPick + pick;
    }

    public int findTargetSumWays(int[] nums, int target) {
        int totSum = 0;
        for (int i : nums) {
            totSum += i;
        }

        // Must be non-negative and even
        if (totSum - target < 0 || (totSum - target) % 2 != 0) {
            return 0;
        }

        int s2 = (totSum - target) / 2;
        int n = nums.length;
        int[][] dp = new int[n][s2 + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return calculate(n - 1, nums, s2, dp);
    }
}
