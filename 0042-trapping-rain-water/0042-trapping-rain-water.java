class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int[] p=new int[n];
        int s[]=new int[n];
        p[0]=height[0];
        s[n-1]=height[n-1];
        for(int i=1;i<n;i++) p[i]=Math.max(height[i],p[i-1]);
        for(int i=n-2;i>=0;i--) s[i]=Math.max(height[i],s[i+1]);
        int ans=0;
        for(int i=0;i<n;i++){
            int left=p[i],right=s[i];
            if(height[i]<=left && height[i]<=right) ans+=Math.min(left,right)-height[i];
        }
        return ans;
    }
}