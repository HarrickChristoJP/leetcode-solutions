class Solution {
    public boolean check(int[] nums) {
        int value=0,n=nums.length;
        for(int i=1;i<n;i++){
            if(nums[i-1]>nums[i]) value++;
        }
        if(nums[0]<nums[n-1]) value++;
        return value<=1;
    }
}