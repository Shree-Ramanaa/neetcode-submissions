class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int memo[][] = new int[text1.length()][text2.length()];
        for(int[] row: memo){
            Arrays.fill(row, -1);
        }

        return helper(text1, text2, 0, 0, memo);
    }

    private int helper(String s1, String s2, int i, int j, int[][] memo){
        if(i == s1.length() || j == s2.length())return 0;

        if(memo[i][j] != -1){
            return memo[i][j];
        }

        
        if(s1.charAt(i) == (s2.charAt(j))){
            return memo[i][j] = 1 + helper(s1, s2, i+1, j+1, memo);
        }

        return memo[i][j] = Math.max(helper(s1,s2,i+1,j,memo),helper(s1,s2,i,j+1,memo));
    }
}
