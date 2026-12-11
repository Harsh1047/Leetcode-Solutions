class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int[] dp = new int[nums.length];
        dp[0] = 1;
        int fmax = 1;
        for(int i=n-1;i>=0;i--){
            int max = 0;
            for(int j=i+1;j<n;j++){
                if(nums[j]%nums[i]==0) max = Math.max(dp[j], max);
            }
            dp[i] = max+1;
            fmax = Math.max(fmax, dp[i]);
        }
        ArrayList<Integer> arl = new ArrayList<>();
        System.out.print(fmax);
        int ind = 0;
        for(int i=0;i<n;i++){
            if(dp[i]==fmax) {
                ind = i;
                break;
            } 
        }
        int prev = nums[ind];
        arl.add(nums[ind]);
        fmax--;
        ind++;
        while(ind<n && fmax>0){
            if(dp[ind]==fmax && nums[ind]%prev == 0){
                prev = nums[ind];
                arl.add(prev);
                fmax--;
            }
            ind++;
        }
        return arl;
    }
}