class Solution {
    public int maxSubArray(int[] nums) {
        int max = Integer.MIN_VALUE, sum = 0;

        for(int n:nums){
            sum+= n;
            max = Math.max(sum,max);
            if(sum<0)sum=0;
        }

        return max;
    }
}
