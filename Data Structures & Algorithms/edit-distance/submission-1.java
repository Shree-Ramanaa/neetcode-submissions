class Solution {
    int memo[][];

    public int minDistance(String w1, String w2) {
        int len1 = w1.length();
        memo = new int[len1][w2.length()];
        for(int[] arr:memo){
            Arrays.fill(arr, -1);
        }
        return h(0,0,w1,w2);
    }

    private int h(int i, int j, String w1, String w2){
        if(i == w1.length() || j == w2.length()){
            if(j == w2.length()){
                return w1.length() - i;
            }

            return w2.length() - j;
        }

        if(memo[i][j] != -1){
            return memo[i][j];
        }

        char c1 = w1.charAt(i), c2 = w2.charAt(j);
        int ans = w1.length();
        if(c1 == c2){
            ans = Math.min(ans, h(i+1, j+1, w1, w2));
        }

        //added a letter
        ans = Math.min(ans, 1 + h(i, j+1, w1, w2));
        //deleted a letter
        ans = Math.min(ans, 1 + h(i+1, j, w1, w2));
        //replaced
        ans = Math.min(ans, 1 + h(i+1, j+1, w1, w2));

        return memo[i][j] = ans;
    }
}
