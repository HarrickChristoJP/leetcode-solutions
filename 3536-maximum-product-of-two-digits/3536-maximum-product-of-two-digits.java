class Solution {
    public int maxProduct(int n) {
        List<Integer> arr=new ArrayList<>();
        int count=0;
        while(n!=0){
            int rem=n%10;
            count++;
            arr.add(rem);
            n/=10;
        }
        /*if(count==2){
            return (n%10)+(n/10);
        }*/
        Collections.sort(arr);
        return arr.get(arr.size()-1)*arr.get(arr.size()-2);
    }
}