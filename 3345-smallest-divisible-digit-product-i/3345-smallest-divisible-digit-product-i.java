class Solution {
    public int smallestNumber(int n, int t) {
        boolean flag=true;
        while(flag){
            if(call(n)%t==0) return n;
            else n++;
        }
        return -1;
    }
    public static int call(int n){
        int ans=1;
        while(n!=0){
            int r=n%10;
            ans*=r;
            n/=10;
        }
        return ans;
    }
}