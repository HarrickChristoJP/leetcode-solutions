class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        Set<Integer> hash=new HashSet<>();
        for(int i=0;i<friends.length;i++) hash.add(friends[i]);
        int[] ans=new int[friends.length];
        int index=0;
        for(int i=0;i<order.length;i++){
            if(hash.contains(order[i])) ans[index++]=order[i];
        }
        return ans;
    }
}