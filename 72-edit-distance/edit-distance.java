class Solution {
    Integer dp[][];
    public int minDistance(String word1, String word2) {
        dp = new Integer[word1.length()][word2.length()];
        // for(int[] row:dp) Arrays.fill(dp[][row],-1);
        return helper(word1, word2, word1.length()-1, word2.length()-1);
    }
    int helper(String s1, String s2, int i, int j){
        if(i==-1) return j+1;
        if(j==-1) return i+1;
        if(dp[i][j]!=null) return dp[i][j];
        int replace = 0;
        int delete = 0;
        int insert = 0;
        if(s1.charAt(i)==s2.charAt(j)) {
            return dp[i][j] = helper(s1, s2, i - 1, j - 1);
        }
        else if(s1.charAt(i)!=s2.charAt(j)){
            replace = 1 + helper(s1,s2,i-1, j-1);
            delete = 1 + helper(s1,s2,i-1,j);
            insert = 1 + helper(s1,s2,i,j-1);
        }
        return dp[i][j] = Math.min(replace, Math.min(delete, insert));
    }
}