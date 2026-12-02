class Solution {
    int[][] dp = new int[101][101];
    int n;

    int find(int x, int y, int[][] g) {
        if (x == n) return 0;
        if (dp[x][y] != -100000) return dp[x][y];
        int ans = g[x][y] + find(x + 1, y, g);
        if (y - 1 >= 0) ans = Math.min(ans, g[x][y] + find(x + 1, y - 1, g));
        if (y + 1 != n) ans = Math.min(ans, g[x][y] + find(x + 1, y + 1, g));
        return dp[x][y] = ans;
    }

    public int minFallingPathSum(int[][] matrix) {
        n = matrix.length;
        int ans = (int) 1e9;
        for (int i = 0; i < 101; ++i)
            for (int j = 0; j < 101; ++j)
                dp[i][j] = -100000;
        for (int i = 0; i < matrix.length; ++i)
            ans = Math.min(ans, find(0, i, matrix));
        return ans;
    }
}
