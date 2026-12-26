class Solution {
    public int maxProduct(int[] nums) {
        int maxprod=nums[0];
        int minprod=nums[0];
        int ans=nums[0];
        int n=nums.length;
        for(int i=1;i<n;i++){
            if(nums[i]<0){
                int temp=maxprod;
                maxprod=minprod;
                minprod=temp;
            }
            maxprod=Math.max(nums[i],nums[i]*maxprod);
            minprod=Math.min(nums[i],nums[i]*minprod);
            ans=Math.max(maxprod,ans);
        }
        return ans;
        
    }
}
