class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        HashMap<Integer,Integer> hash=new HashMap<>();
        for(int i=0;i<n;i++){
            if(hash.containsKey(target-nums[i])) return new int[]{hash.get(target-nums[i]),i};
            else hash.put(nums[i],i);

        }
        return new int[]{};
    }
}