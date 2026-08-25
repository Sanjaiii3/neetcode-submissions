class Solution {
    public int lengthOfLastWord(String s) {
        s=s.trim();
       int r=s.lastIndexOf(" ");
       int ans=s.length()-r-1;
       return ans;
    }
}