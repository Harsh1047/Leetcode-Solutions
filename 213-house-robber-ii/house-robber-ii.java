class Solution {
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        Integer[] dp1 = new Integer[nums.length];
        Integer[] dp2 = new Integer[nums.length];
        int res1 = helper(nums.length-1, nums, 0, dp1);
        int res2 = helper(nums.length, nums, 1, dp2);
        return Math.max(res1, res2);
    }

    int helper(int n, int[] nums, int i, Integer[] dp){
        if(i>=n) return 0;
        if(dp[i]!=null) return dp[i];
        int pick = nums[i] + helper(n, nums, i+2, dp);
        int skip = helper(n, nums, i+1, dp);
        return dp[i] = Math.max(pick, skip);
    }
}