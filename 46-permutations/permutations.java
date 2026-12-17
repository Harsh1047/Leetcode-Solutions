class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arl = new ArrayList<>();
        boolean[] check = new boolean[nums.length];
        helper(nums, check, arl, ans);
        return ans;
    }
    void helper(int[] nums, boolean[] check, List<Integer> arl, List<List<Integer>> ans){
        int n = nums.length;
        if(arl.size() == n){
            List<Integer> copy = new ArrayList<>(arl);
            ans.add(copy);
            return;
        }
        for(int i=0;i<n;i++){
            if(!check[i]){
                arl.add(nums[i]);
                check[i] = true;
                helper(nums, check, arl, ans);
                arl.remove(arl.size()-1);
                check[i] = false;
            }
        }
    }
}