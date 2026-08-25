class Solution {
    public int scoreOfString(String s) {
        int sum=0;
        for(int i=0;i<s.length()-1;i++){
            int ch=s.charAt(i)-'a';
            int ch1=s.charAt(i+1)-'a';
           sum+=Math.abs(ch-ch1);
        }
      return sum;
    }
}