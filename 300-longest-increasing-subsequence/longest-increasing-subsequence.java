class Solution {
    int[][] dp;
    public int lengthOfLIS(int[] nums) {
        dp = new int[nums.length+1][nums.length+1];
        for(int[] n : dp) Arrays.fill(n, -1);
        return helper(nums, -1, 0);
    }

    int helper(int[] nums, int prev, int idx){
        if(idx == nums.length) return 0;
        if(dp[prev+1][idx]!=-1) return dp[prev+1][idx];
        int skip = helper(nums, prev, idx+1);
        if(prev!=-1 && nums[idx]<=nums[prev]) return skip;
        int pick = 1 + helper(nums, idx, idx+1);
        return dp[prev+1][idx] = Math.max(pick, skip);
    }
}