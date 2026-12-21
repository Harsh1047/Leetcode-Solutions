class Solution {
    public boolean canPartition(int[] nums) {
        int total = 0;
        for(int i=0;i<nums.length;i++){
            total += nums[i];
        }
        if(total%2!=0) return false;
        Boolean[][] dp = new Boolean[nums.length][total + 1];
        return helper(nums, 0, 0, total/2, dp);
    }
    boolean helper(int[] nums, int i, int sum, int total, Boolean[][] dp){
        if (sum > total) return false;
        if(i==nums.length){
            if(sum==total) return true;
            return false;
        }
        if(dp[i][sum]!=null) return dp[i][sum];
        boolean pick = helper(nums, i+1, sum+nums[i], total, dp);
        boolean skip = helper(nums, i+1, sum, total, dp);
        return dp[i][sum] = pick || skip;
    }
}