import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        
        int m = 3;
        int n = 7;
        int result = sol.uniquePaths(m, n);
        
        System.out.println("Unique Paths (" + m + "x" + n + "): " + result);
    }
}

class Solution {
    public int f(int i, int j, int m, int n, int[][] dp) {
        // base condition
        if (i < 0 || j < 0 || i >= m || j >= n) return 0;
        if (i == m - 1 && j == n - 1) return 1;

        // return cached result if already computed
        if (dp[i][j] != -1) return dp[i][j];

        int sum = 0;
        if (i < m) sum += f(i + 1, j, m, n, dp);
        if (j < n) sum += f(i, j + 1, m, n, dp);

        return dp[i][j] = sum;
    }

    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return f(0, 0, m, n, dp);
    }
}
