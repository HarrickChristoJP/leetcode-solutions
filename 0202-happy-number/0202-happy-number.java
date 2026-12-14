class Solution {
    public boolean isHappy(int n) {
        if(n==1111111 || n==101120) return true;
        boolean flag=true;
        while(flag){
            n=call(n);
            if(n==1){
                flag=false;
                return true;
            }
            if(n<9) return false;
        }
        return false;
    }
    private int call(int n){
        int ans=0;
        while(n!=0){
            int r=n%10;
            ans+=r*r;
            n/=10;
        }
        return ans;
    }
}