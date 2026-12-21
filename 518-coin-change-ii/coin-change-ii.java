class Solution {
    public int change(int amount, int[] coins) {
        Integer[][] dp = new Integer[amount + 1][coins.length];
        return helper(amount, coins, 0, dp);
    }

    int helper(int amount, int[] coins, int i, Integer[][] dp){
        if(amount == 0) return 1;
        if(i==coins.length) return 0;
        if(dp[amount][i] != null) return dp[amount][i];
        int pick = 0;
        if (coins[i] <= amount) pick = helper(amount - coins[i], coins, i, dp);
        int skip = helper(amount, coins, i+1, dp);

        return dp[amount][i] = pick + skip;
    }
}