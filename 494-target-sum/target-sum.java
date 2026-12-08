class Solution {
    public int findTargetSumWays(int[] nums, int target) {
       return helper(nums, target, 0, 0);
    }
    int helper(int[] nums, int target, int sum, int i){
        if(i==nums.length){
            if(sum == target) return 1;
            else return 0;
        }
        int pick = helper(nums, target, sum+nums[i], i+1);
        int skip = helper(nums, target, sum-nums[i], i+1);
        return pick + skip;
    }
}