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

        boolean[] prev = new boolean[target + 1];
        prev[0] = true; // target == 0 is always achievable

        if (nums[0] <= target) {
            prev[nums[0]] = true;
        }

        for (int index = 1; index < n; index++) {
            boolean[] cur = new boolean[target + 1];
            cur[0] = true; // maintain base case for target == 0 in every row

            for (int t = 1; t <= target; t++) {
                boolean notTake = prev[t];
                boolean take = false;
                if (nums[index] <= t) {
                    take = prev[t - nums[index]];
                }
                cur[t] = take || notTake;
            }
            prev = cur;
        }

        return prev[target];
    }
}
