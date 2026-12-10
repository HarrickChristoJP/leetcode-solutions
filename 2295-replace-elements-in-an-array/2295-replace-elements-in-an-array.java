class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int oldValue = operations[i][0] ,newValue = operations[i][1];
            int index = map.get(oldValue);
            nums[index] = newValue;
            map.remove(oldValue);
            map.put(newValue,index);
        }

        return nums;
    }
}