class Solution {
    public int maxProfit(int[] prices) {
        // int maxi = 0;
        // int n = prices.length;
        // for (int i = 0; i < n; i++) {
        //     int curr_max = 0;
        //     for (int j = i + 1; j < n; j++) {
        //         if (prices[j] > prices[i]) {
        //             curr_max = Math.max(curr_max, prices[j] - prices[i]);
        //         }
        //     }
        //     maxi = Math.max(maxi, curr_max);
        // }
        // return maxi; --> brute force


        // int max = 0;
        // int min = Integer.MAX_VALUE;
        // for(int i=0;i<prices.length;i++){
        //     min = Math.min(min,prices[i]);
        //     int price = prices[i] - min;
        //     max = Math.max(max,price);
        // }
        // return max;

        int min = prices[0];
        int max = 0;
        for(int i=1;i<prices.length;i++){
            int cost = prices[i] - min;
            max = Math.max(max,cost);
            min = Math.min(min,prices[i]);
        }
        return max;
    }
}
