
/*class Solution {
    public int maxProduct(int[] nums) {
        int first=nums[0],sec=nums[0],n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]>first){
                sec=first;
                first=nums[i];
            }
            else if(nums[i]<first && nums[i]>sec) sec=nums[i];
        }
        return (first-1)*(sec-1);
    }
}*/
class Solution {
    public int maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        return (nums[n-1] - 1) * (nums[n-2] - 1);
    }
}