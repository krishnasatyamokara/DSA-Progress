class Solution {
    public int minCut(String s) {
        int n = s.length();
        
        // 1. Precompute all palindromes in O(N^2)
        boolean[][] isPal = new boolean[n][n];
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j) && (j - i <= 2 || isPal[i + 1][j - 1])) {
                    isPal[i][j] = true;
                }
            }
        }

        // 2. Your exact DP logic using O(1) palindrome checks
        int[] dp = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            int minCost = Integer.MAX_VALUE;
            for (int j = i; j < n; j++) {
                if (isPal[i][j]) {
                    minCost = Math.min(minCost, 1 + dp[j + 1]);
                }
            }
            dp[i] = minCost;
        }
        
        return dp[0] - 1;
    }
}
