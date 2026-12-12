class Solution {
    public int jump(int[] nums) {
        int steps = 0;
        int i = 0, j = 0;
        int max = 0;

        while(i < nums.length - 1 && j < nums.length - 1){
            while(i <= j && j < nums.length - 1){
                max = Math.max(max, i + nums[i]);
                i++;
            }
            steps++;
            j = max;
        }

        return steps;
    }
}