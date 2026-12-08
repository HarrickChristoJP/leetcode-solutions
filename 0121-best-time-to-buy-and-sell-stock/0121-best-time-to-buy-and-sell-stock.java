/* Brute Force class Solution {
    public int maxProfit(int[] prices) {
        int ans=Integer.MIN_VALUE,n=prices.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int value=prices[j]-prices[i];
                ans=Math.max(value,ans);
            }
        }
        if(ans<0) return 0;
        return ans;
    }
}*/
class Solution {
    public int maxProfit(int[] prices) {
        int min=Integer.MAX_VALUE,ans=0;
        for(int i=0;i<prices.length;i++){
            if(prices[i]<min) min=prices[i];
            ans=Math.max(ans,prices[i]-min);
        }
        return ans;
    }
}