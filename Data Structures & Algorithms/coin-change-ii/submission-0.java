class Solution {
    public int change(int amount, int[] coins) {
        int len = coins.length;
        int[][] dp = new int[len + 1][amount + 1];
        dp[len][0] = 1;

        for(int i=len - 1; i>=0; i--){
            for(int t=0; t<=amount; t++){
                dp[i][t] = dp[i+1][t];
                if(t >= coins[i]){
                    dp[i][t] += dp[i][t - coins[i]];
                }
            }
        }


        return dp[0][amount];
    }
}
