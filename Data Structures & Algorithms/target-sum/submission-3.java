class Solution {
    private int totalSum;
    public int findTargetSumWays(int[] nums, int target) {
        for (int num : nums) totalSum += num;
        int memo[][] = new int [nums.length][2 * totalSum + 1];
        for(int[] arr : memo){
            Arrays.fill(arr, -1);
        }
        return helper(nums, 0, 0, target, memo);
    }

    private int helper(int[] nums, int i , int total, int target, int[][] memo){
        if(nums.length == i){
            return  total == target ? 1 : 0;
        }

        if(memo[i][total + totalSum] != -1)return memo[i][total + totalSum];

        return memo[i][total + totalSum] = helper(nums, i+1, total + nums[i], target, memo) + helper(nums, i+1, total - nums[i], target, memo);
    }
}
