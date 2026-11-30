class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for(int no:nums)sum += no;
        if(sum%2 == 1)return false;
        int len = nums.length;
        boolean dp[][] = new boolean[len+1][sum/2 + 1];
        dp[len][0] = true;

        for(int i=len-1; i>=0; i--){
            for(int j=0; j<=sum/2; j++){
                dp[i][j] = dp[i+1][j] || (j >= nums[i] && dp[i+1][j - nums[i]]);
            }
        }

        return dp[0][sum/2];
    }

    // Memo
    // int memo[][];
    // public boolean canPartition(int[] nums) {
    //     int sum = 0;
    //     for(int no:nums)sum+=no;
    //     if(sum % 2 == 1)return false;
    //     memo = new int[nums.length][sum/2 + 1];
    //     for(int[] rows:memo){
    //         Arrays.fill(rows, -1);
    //     }

    //     return helper(nums, 0, sum/2);
    // }


    // private boolean helper(int[] nums, int i, int remaining){
    //     if(remaining == 0){
    //         return true;
    //     }

    //     if(i==nums.length || remaining < 0){
    //         return false;
    //     }

    //     if(memo[i][remaining] != -1){
    //         return memo[i][remaining] == 1;
    //     }

    //     boolean pos = helper(nums, i+1,remaining - nums[i]) || helper(nums, i+1,remaining);
    //     memo[i][remaining] = pos ? 1 : 0;

    //     return pos; 
    // }
}