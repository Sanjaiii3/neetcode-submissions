class Solution {
    public boolean isPalindrome(String s) {
      s=s.replaceAll("[^A-Za-z0-9]","").toLowerCase();  
      StringBuilder sb=new StringBuilder();
      for(int i=0;i<s.length();i++){
        sb.append(s.charAt(i));
      }
      sb.reverse();
      return s.equals(sb.toString());
    }
}
