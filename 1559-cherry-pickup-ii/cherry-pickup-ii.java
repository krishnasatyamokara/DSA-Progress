import java.util.Arrays;

class Solution {
    public int fun(int i, int j1, int j2, int row, int col, int[][] grid, int[][][] dp) {
        if (j1 < 0 || j2 < 0 || j1 >= col || j2 >= col) {
            return (int) -1e8;
        }
        
        if (i == row - 1) {
            if (j1 == j2) return grid[i][j1];
            else return grid[i][j1] + grid[i][j2];
        }
        
        if (dp[i][j1][j2] != -1) {
            return dp[i][j1][j2];
        }
        
        int maxi = (int) -1e8;
        for (int dj1 = -1; dj1 <= 1; dj1++) {
            for (int dj2 = -1; dj2 <= 1; dj2++) {
                int val = (j1 == j2) ? grid[i][j1] : grid[i][j1] + grid[i][j2];
                val += fun(i + 1, j1 + dj1, j2 + dj2, row, col, grid, dp);
                maxi = Math.max(maxi, val);
            }
        }
        
        return dp[i][j1][j2] = maxi;
    }

    public int cherryPickup(int[][] grid) {
        int r = grid.length;
        int c = grid[0].length;
        
        int[][][] dp = new int[r][c][c];
        for (int[][] row2D : dp) {
            for (int[] row1D : row2D) {
                Arrays.fill(row1D, -1);
            }
        }
        
        return fun(0, 0, c - 1, r, c, grid, dp);
    }
}
