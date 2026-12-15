class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int count=0;
        int j=0; int i=0;
        while(i < Math.min(g.length, s.length) && j < s.length){
            if(g[i]>s[j]) j++;
            else{
                count++;
                i++;
                j++;
            }
        }
        return count;
    }
}