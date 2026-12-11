class Solution {
    private Boolean[][] dp;
    private String s, p;

    public boolean isMatch(String s, String p) {
        this.s = s; this.p = p;
        dp = new Boolean[s.length()][p.length()];
        return h(s.length() - 1, p.length() - 1);
    }

    private boolean h(int i, int j) {
        if (j < 0) return i < 0;
        if (i >= 0 && dp[i][j] != null) return dp[i][j];

        boolean ans;
        if (p.charAt(j) == '*') {
            ans = h(i, j - 2)                                   // x* matches nothing
               || (i >= 0 && same(i, j - 1) && h(i - 1, j));     // x* uses s[i], stays
        } else {
            ans = i >= 0 && same(i, j) && h(i - 1, j - 1);
        }

        if (i >= 0) dp[i][j] = ans;
        return ans;
    }

    private boolean same(int i, int j) {
        return p.charAt(j) == '.' || p.charAt(j) == s.charAt(i);
    }
}