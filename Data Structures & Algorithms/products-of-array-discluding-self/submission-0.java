class Solution {
    public int[] productExceptSelf(int[] nums) {
        int []ans=new int[nums.length];
        int pd=1;
        int zc=0;
        int ind=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
              ind=i;
             zc++;
             continue;
            }
             pd*=nums[i];
        }           
       
        if(zc>1){
        return ans;
        }
       for(int i=0;i<nums.length;i++){
        if(zc==1){
            ans[ind]=pd;
            return ans;
        }
        ans[i]=pd/nums[i];
       }
       return ans;
    }
}
