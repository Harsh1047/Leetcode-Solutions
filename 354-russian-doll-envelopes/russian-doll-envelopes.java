class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        Arrays.sort(envelopes, (a, b) -> (a[0] != b[0]) ? Integer.compare(a[0], b[0]) : Integer.compare(b[1], a[1]));
        ArrayList<Integer> arl = new ArrayList<>();
        for(int[] env : envelopes){
            int ele = env[1];
            if(arl.size() == 0 || ele > arl.get(arl.size()-1)) arl.add(ele);
            else{
                replaceLB(ele, arl);
            }
        }
        return arl.size();
    }
    void replaceLB(int ele, ArrayList<Integer> arl){
        int lb = -1;
        int low = 0;
        int high = arl.size()-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(arl.get(mid)>=ele){
                lb = mid;
                high = mid-1;
            }
            else {
                low = mid+1;
            }
        }
        arl.set(lb, ele);
    }
}