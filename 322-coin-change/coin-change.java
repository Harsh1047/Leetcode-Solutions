class Solution {
    public int coinChange(int[] coins, int amount) {
        int[][] dp = new int[coins.length][amount+1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        int ans = helper(0, coins, amount, dp);
        if(ans >= (int)1e9) return -1;
        return ans;
    }
    int helper(int i, int[] coin, int amount, int[][] dp){
        if (amount == 0) return 0;
        if (amount < 0 || i == coin.length) return (int) 1e9;
        if(dp[i][amount]!=-1) return dp[i][amount];
        int pick = 1 + helper(i, coin, amount-coin[i], dp);
        int skip = helper(i+1, coin, amount, dp);
        return dp[i][amount] = Math.min(pick, skip);
    }
}