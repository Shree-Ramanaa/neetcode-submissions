class Solution {
    int[][] memo;
    public int longestIncreasingPath(int[][] matrix) {
        int ans = 0;
        memo = new int[matrix.length][matrix[0].length];

        for(int[] a:memo){
            Arrays.fill(a,-1);
        }

        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                ans = Math.max(ans,h(i,j,matrix));
            }
        }

        return ans + 1;
    }

    private int h(int i, int j, int[][] matrix){
        int ans = 0;
        if(memo[i][j] != -1)return memo[i][j];

        if(i+1<matrix.length && matrix[i][j] < matrix[i+1][j]){
            ans = Math.max(ans, 1+h(i+1, j, matrix));
        }

        if(j+1<matrix[0].length && matrix[i][j] < matrix[i][j+1]){
            ans = Math.max(ans, 1+h(i, j+1, matrix));
        }

        if(i-1>=0 && matrix[i][j] < matrix[i-1][j]){
            ans = Math.max(ans, 1+h(i-1, j, matrix));
        }

        if(j-1>=0 && matrix[i][j] < matrix[i][j-1]){
            ans = Math.max(ans, 1+h(i, j-1, matrix));
        }

        return memo[i][j] = ans;
    }
}