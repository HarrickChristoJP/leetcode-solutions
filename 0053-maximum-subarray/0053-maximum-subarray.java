class Solution {
    public int maxSubArray(int[] nums) {
        
        int sum=nums[0],total=0;
        for(int i=0;i<nums.length;i++){
            total+=nums[i];
            sum=Math.max(sum,total);
            if(total<0) total=0;
        }
     
        return sum;
    }
}