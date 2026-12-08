class Solution {
    int dp[][];
    public int numDistinct(String s, String t) {
        dp = new int[s.length()][t.length()];

        for(int[] a:dp)Arrays.fill(a,-1);
        return h(0,0,s,t);
    }

    private int h(int i, int j, String s, String t){
        if(j == t.length()){
            return 1;
        }

        if(i == s.length()){
            return 0;
        }

        if(dp[i][j] != -1)return dp[i][j];

        int ans = 0;
        if(s.charAt(i) == t.charAt(j)){
            ans  += h(i+1, j+1, s, t);
        }

        ans += h(i+1, j, s, t);

        return dp[i][j] = ans;
    }
}