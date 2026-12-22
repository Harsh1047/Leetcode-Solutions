class Solution {
    public int minDeletion(String s, int k) {
        Integer[] hash = new Integer[26];
        Arrays.fill(hash, 0);
        for(int i=0;i<s.length();i++){
            hash[s.charAt(i)-'a']++;
        }
        Arrays.sort(hash, Collections.reverseOrder());
        int count = 0;
        for(int i=0;i<k && i<26;i++){
            count += hash[i];
        }
        return s.length() - count;
    }
}