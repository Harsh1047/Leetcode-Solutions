class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int l = 0;
        for(int i=0;i<words.length;i++){
            for(int j=0;j<words[i].length();j++){
                if(l==s.length() || s.charAt(l++) != words[i].charAt(j)) return false;
                // if(l==s.length()) return false;
            }
            if(l==s.length()) return true;
        }
        // for(int i=0;i<s.length();i++){
        //     if(s.charAt(i) != s2.charAt(i)) return false;
        // }
        return false;
    }
}