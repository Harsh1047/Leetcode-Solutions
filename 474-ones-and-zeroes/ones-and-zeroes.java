class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
        Integer[][][] dp = new Integer[strs.length][m+1][n+1];
        return helper(0, strs, m, n, dp);
    }
    int helper(int i, String[] arr, int m, int n, Integer[][][] dp){
        if(i==arr.length) return 0;
        if(m==0 && n==0) return 0;
        if(dp[i][m][n]!=null) return dp[i][m][n];
        int zero = 0; int one = 0;
        for(int j=0;j<arr[i].length();j++){
            if(arr[i].charAt(j)=='0') zero++;
            else one++;
        }
        int pick = 0;
        if(m>=zero && n>=one) pick = 1 + helper(i+1, arr, m-zero, n-one, dp);
        int skip = helper(i+1, arr, m, n, dp);
        return dp[i][m][n] = Math.max(pick ,skip);
    }
}