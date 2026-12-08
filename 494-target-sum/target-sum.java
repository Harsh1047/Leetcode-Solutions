class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int abSum = 0;
        for(int ele : nums) abSum += Math.abs(ele);
        int[][] dp = new int[nums.length][2*abSum+1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return helper(nums, target, 0, 0, dp, abSum);
    }
    int helper(int[] nums, int target, int sum, int i, int[][] dp, int abSum){
        if(i==nums.length){
            if(sum == target) return 1;
            else return 0;
        }
        if(dp[i][abSum + sum]!=-1) return dp[i][abSum + sum];
        int pick = helper(nums, target, sum+nums[i], i+1, dp, abSum);
        int skip = helper(nums, target, sum-nums[i], i+1, dp, abSum);
        return dp[i][abSum + sum] = pick + skip;
    }
}