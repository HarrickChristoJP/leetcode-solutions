class Solution {
    public int maxSubArray(int[] nums) {
        int ans=Integer.MIN_VALUE,count=0;
        for(int num:nums){
            count+=num;
            ans=Math.max(count,ans);
            if(count<0) count=0;
        }
        return ans;
    }
}