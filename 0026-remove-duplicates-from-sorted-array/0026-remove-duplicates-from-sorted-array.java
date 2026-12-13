class Solution {
    public int removeDuplicates(int[] nums) {
        int left=0,n=nums.length,right=1;
        if(n==1) return nums[0];
        while(right<=n-1){
            if(nums[left]!=nums[right]){
                left++;
                nums[left]=nums[right++];
            }
            else {
                right++;
            }
        
        }
        return left+1;
    }
}