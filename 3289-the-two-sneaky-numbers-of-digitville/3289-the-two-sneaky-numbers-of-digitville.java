class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        Set<Integer> hash=new HashSet<>();
        int[] ans=new int[2];
        int index=0;
        for(int num:nums){
            if(hash.contains(num)){
                ans[index++]=num;
            }
            else hash.add(num);
        }
        return ans;
    }
}