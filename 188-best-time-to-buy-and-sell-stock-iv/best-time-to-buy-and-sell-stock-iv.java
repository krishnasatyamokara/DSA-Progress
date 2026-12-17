class Solution {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        if (n == 0 || k == 0) return 0;

        int[][] curr = new int[2][k + 1];
        int[][] next = new int[2][k + 1];

        for (int index = n - 1; index >= 0; index--) {
            for (int buy = 0; buy <= 1; buy++) {
                for (int limit = 1; limit <= k; limit++) {
                    int profit = 0;
                    if (buy == 1) {
                        int Buy = -prices[index] + next[0][limit];
                        int skip = next[1][limit];
                        profit = Math.max(Buy, skip);
                    } else {
                        int sell = prices[index] + next[1][limit - 1];
                        int skip = next[0][limit];
                        profit = Math.max(sell, skip);
                    }
                    curr[buy][limit] = profit;
                }
            }

            for (int buy = 0; buy <= 1; buy++) {
                System.arraycopy(curr[buy], 0, next[buy], 0, k + 1);
            }
        }

        return next[1][k];
    }
}
