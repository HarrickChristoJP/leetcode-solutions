class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n=nums.length;
        int[] p=new int[n];
        int[] s=new int[n];
        int[] ans=new int[n];

        for(int i = 1; i < n; i++) p[i] = p[i - 1] + nums[i - 1];
        for(int i=n-2;i>=0;i--) s[i]=s[i+1]+nums[i+1];

        for(int i=0;i<n;i++){
            ans[i]=Math.abs(p[i]-s[i]);
        }
        return ans;
    }
}