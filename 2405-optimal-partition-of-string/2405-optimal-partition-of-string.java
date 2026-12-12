/*
class Solution {
    public int partitionString(String s) {
        int ans=0;
        List<Character> arr=new ArrayList<>();
        for(int i=0;i<s.length();i++){
            if(!arr.contains(s.charAt(i))){
                arr.add(s.charAt(i));

            }
            else{
                ans++;
                arr.clear();
                arr.add(s.charAt(i));
            }
        }
        //if(ans==s.length()-1 || ans==0) return ans+1;
        return ans+1;
    }
}*/
class Solution {
    public int partitionString(String s) {
        int ans=0;
        Set<Character> arr=new HashSet<>();
        for(int i=0;i<s.length();i++){
            if(!arr.contains(s.charAt(i))){
                arr.add(s.charAt(i));

            }
            else{
                ans++;
                arr.clear();
                arr.add(s.charAt(i));
            }
        }
        //if(ans==s.length()-1 || ans==0) return ans+1;
        return ans+1;
    }
}