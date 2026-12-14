class Solution {
    Integer[][] dp;
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int minAns = Integer.MAX_VALUE;
        dp = new Integer[n+1][n+1];
        
        for (int col = 0; col < n; col++) {
            minAns = Math.min(minAns, helper(matrix, 0, col, n));
        }
        return minAns;
    }
    int helper(int[][] matrix, int i, int j, int n){
        if(i==n || j==n) return 0;
        if(dp[i][j]!=null) return dp[i][j];
        int pickleft = (int) 1e9;
        int pickright = (int) 1e9;
        int pickdown = helper(matrix, i+1, j, n);
        if(j>0) pickleft = helper(matrix, i+1, j-1, n);
        if(j<n-1) pickright = helper(matrix, i+1, j+1, n);
        return dp[i][j] = matrix[i][j] + Math.min(pickdown, Math.min(pickleft, pickright));
    }
}