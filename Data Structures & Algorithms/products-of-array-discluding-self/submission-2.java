class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] res=new int[n];
        int ans=1;
        for(int i=0;i<n;i++){
            ans=ans*nums[i];
        }
        
        for(int j=0;j<n;j++){
            int temp=ans;
            if(nums[j]==0){
                temp=1;
                for(int k=0;k<n;k++){
                    if(k==j) continue;
                    temp=temp*nums[k];
                }       
                res[j]=temp;
                continue;   
            }
            temp=temp/nums[j];
            res[j]=temp;
        }
        return res;
    }
}  
