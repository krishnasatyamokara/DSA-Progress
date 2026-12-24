class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        
        List<Integer> num = new ArrayList<>();
        num.add(1); // Left boundary
        for (int val : nums) {
            num.add(val);
        }
        num.add(1); // Right boundary

        // Size n + 2 to prevent IndexOutOfBounds when idx == n (idx + 1 == n + 1)
        // Default values are already 0, which serves as the base case for i > j
        int[][] dp = new int[n + 2][n + 2];

        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= n; j++) {
                if (i > j) continue;
                
                int maxi = Integer.MIN_VALUE;
                for (int idx = i; idx <= j; idx++) {
                    int cost = num.get(i - 1) * num.get(idx) * num.get(j + 1) 
                               + dp[i][idx - 1] + dp[idx + 1][j];
                    maxi = Math.max(maxi, cost);
                }
                dp[i][j] = maxi;
            }
        }
        
        return dp[1][n];
    }
}
