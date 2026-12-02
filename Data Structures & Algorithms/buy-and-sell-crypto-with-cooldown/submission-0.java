class Solution {
    public int maxProfit(int[] prices) {
        int len = prices.length;
        int dp[][] = new int[len+2][2];

        for(int i=len-1; i>=0; i--){
            for(int j=0; j<2; j++){
                if(j==0){
                    dp[i][0] = Math.max(dp[i+1][0], dp[i+1][1] - prices[i]);
                } else {
                    dp[i][1] = Math.max(dp[i+1][1], dp[i+2][0] + prices[i]);
                }
            }
        }

        return dp[0][0];
    }
}
