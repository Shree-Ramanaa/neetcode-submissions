class Solution {
    public int singleNumber(int[] nums) {
        int no = 0;
        for(int i:nums)no^=i;
        return no;
    }
}
