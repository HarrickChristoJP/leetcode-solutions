class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int n=nums.length,min=nums[0],max=nums[0],holder=0;
        List<Integer> arr=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(nums[i]<min) min=nums[i];
            if(nums[i]>max) max=nums[i];
            arr.add(nums[i]);
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=min;i<=max;i++){
            if(!arr.contains(i)) ans.add(i);
        }
        return ans;
    }
}