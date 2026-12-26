class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> hash=new HashSet<>();
        int n=bulbs.size();
        for(int i=0;i<n;i++){
            int bulb=bulbs.get(i);
            if(hash.contains(bulb)){
                hash.remove(bulb);
            }
            else hash.add(bulb);
        }
        List<Integer> ans=new ArrayList<>(hash);
        //for (int value : hash) ans.add(value);
        Collections.sort(ans);
        return ans;

    }
}