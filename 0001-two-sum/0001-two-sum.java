class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> hash=new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(hash.containsKey(target-nums[i])) return new int[]{hash.get(target-nums[i]),i};
            hash.put(nums[i],i);
        }
        return new int[]{};
    }
}