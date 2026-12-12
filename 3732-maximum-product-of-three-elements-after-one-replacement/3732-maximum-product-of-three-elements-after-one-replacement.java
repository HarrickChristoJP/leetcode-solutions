/*
class Solution {
    public long maxProduct(int[] nums) {
        long num=(long)Math.pow(10,5),ans=1;
        int count=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0 ){
                ans*=(long)nums[i];
            }
            else if(count<1 && nums[i]==0){
                ans*=0;
            }
            else count--;
        }
        if(ans<0) return ans*num*-1;
        return ans*num;
    }
}*/
class Solution {
    public long maxProduct(int[] nums) {
        long value=(long)Math.pow(10,5),ans=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0) nums[i]*=-1;
        }
        Arrays.sort(nums);
        int n=nums.length;
        return value*nums[n-1]*nums[n-2];
    }
}