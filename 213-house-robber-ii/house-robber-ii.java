class Solution {
    public int rob(int[] nums) {
        if (nums.length == 1) {
            return nums[0];
        }
        int[] dp1 = new int[nums.length];
        int[] dp2 = new int[nums.length];  
        Arrays.fill(dp1, -1);
        Arrays.fill(dp2, -1);
        return Math.max(helper(nums, nums.length-2, 0, dp1), helper(nums, nums.length-1, 1, dp2));
    }

    int helper(int[] nums, int n, int ind, int[] dp){
        if(ind > n) return 0;
        if(dp[ind]!=-1) return dp[ind];
        int pick = nums[ind] + helper(nums, n, ind+2, dp);
        int skip = helper(nums, n, ind+1, dp);
        return dp[ind] = Math.max(pick, skip);
    }
}