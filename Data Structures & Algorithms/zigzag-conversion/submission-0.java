class Solution {
    public String convert(String s, int n) {
      StringBuilder[] sb=new StringBuilder[n];
      for(int i=0;i<n;i++){
        sb[i]=new StringBuilder();
      }  
      boolean b=false;
      int i=0;
      for(char ch:s.toCharArray()){
        sb[i].append(ch);
        if(i==0||i==n-1){
            b=!b;
        }
        if(b){
            i++;
        }
        else{
            i--;
        }
      }
      StringBuilder ans=new StringBuilder();
      for(StringBuilder a:sb){
        ans.append(a);
      }
      return ans.toString();
    }
}