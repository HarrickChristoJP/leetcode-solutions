class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length,ans=1;
        int[] left=new int[n],right=new int[n];
        for(int i=0;i<n;i++){
            left[i]=1;
            if(i>0 && nums[i]>=nums[i-1]){
                left[i]=left[i-1]+1;
            }
            ans=Math.max(ans,left[i]);
        }
        for(int i=n-1;i>=0;i--){
            right[i]=1;
            if(i<n-1 && nums[i]<=nums[i+1]){
                right[i]=right[i+1]+1;
            }
        }
        for(int i=0;i<n;i++){
            int a=(i>0)?left[i-1]:0;
            int b=(i<n-1)?right[i+1]:0;

            if(i>0 && i<n-1 && nums[i-1]>nums[i+1]){
                ans=Math.max(ans,Math.max(a+1,b+1));
            }
            else{
                ans=Math.max(ans,a+b+1);
            }
        }
        return ans;
    }
}