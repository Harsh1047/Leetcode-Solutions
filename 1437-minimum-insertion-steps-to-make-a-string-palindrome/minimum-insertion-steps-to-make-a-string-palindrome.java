class Solution {
    int dp[][];
    public int minInsertions(String s) {
         dp = new int[s.length()][s.length()];
        String s2 = new StringBuilder(s).reverse().toString();
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return s.length()-helper(s, s2, 0, 0);
    }
    public int helper(String text1, String text2, int i, int j){
        if (i == text1.length() || j == text2.length()) {
            return 0;
        }
        if(dp[i][j]!=-1) return dp[i][j];
        if (text1.charAt(i) == text2.charAt(j)) 
            return dp[i][j] = 1 + helper(text1, text2, i + 1, j + 1);
        return dp[i][j] = Math.max(
            helper(text1, text2, i + 1, j), 
            helper(text1, text2, i, j + 1)
        );
    }
}