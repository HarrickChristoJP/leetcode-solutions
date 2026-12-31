class Solution {
    public int averageValue(int[] nums) {
        int ans=0,count=0;
        for(int i=0;i<nums.length;i++){
            int num=nums[i];
            if(num%2==0 && num%3==0){
                ans+=num;
                count++;
            }
        }
        if(count==0) return 0;
        return ans/count;
    }
}