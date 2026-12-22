class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int totSum = 0;
        for (int num : nums) {
            totSum += num;
        }

        if (totSum - target < 0 || (totSum - target) % 2 != 0) {
            return 0;
        }

        int s2 = (totSum - target) / 2;
        int n = nums.length;
        int[] prev = new int[s2 + 1];

        // 1. Base case initialization (idx == 0)
        if (nums[0] == 0) {
            prev[0] = 2; // 2 ways: pick 0 or not pick 0
        } else {
            prev[0] = 1; // 1 way: not pick nums[0]
        }

        if (nums[0] != 0 && nums[0] <= s2) {
            prev[nums[0]] = 1; // 1 way: pick nums[0]
        }

        // 2. Space-optimized DP transition
        for (int idx = 1; idx < n; idx++) {
            int[] cur = new int[s2 + 1];
            for (int t = 0; t <= s2; t++) {
                int notPick = prev[t];
                int pick = 0;
                if (nums[idx] <= t) {
                    pick = prev[t - nums[idx]];
                }
                cur[t] = notPick + pick;
            }
            prev = cur;
        }

        return prev[s2];
    }
}
