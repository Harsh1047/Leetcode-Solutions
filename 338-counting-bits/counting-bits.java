class Solution {
    public int[] countBits(int n) {
        int[] arr = new int[n+1];
        int j=2;
        if(n+1>=1) arr[0] = 0;
        if(n+1>=2) arr[1] = 1;
        if(n+1>=3) arr[2] = 1;
        if(n+1>=4) arr[3] = 2;
        if(n+1>=5) arr[4] = 1;
        for(int i=4;i<=n;i++){
            if(i%Math.pow(2,j) == 0) {
                arr[i] = 1;
                j++;
            }
            else {
                int prevPower = (int) Math.pow(2, j - 1);
                arr[i] = 1 + arr[i - prevPower];
            }
        }
        return arr;
    }
}