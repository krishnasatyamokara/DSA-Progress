class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];

        int excludeLast = robLinear(nums, 0, n - 2);
        int excludeFirst = robLinear(nums, 1, n - 1);

        return Math.max(excludeLast, excludeFirst);
    }

    private int robLinear(int[] nums, int start, int end) {
        int prev1 = 0; // Represents dp[i - 1]
        int prev2 = 0; // Represents dp[i - 2]

        for (int i = start; i <= end; i++) {
            int incl = nums[i] + prev2;
            int excl = prev1;

            int current = Math.max(incl, excl);

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}
