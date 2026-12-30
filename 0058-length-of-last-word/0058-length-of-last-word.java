/*class Solution {
    public int lengthOfLastWord(String s) {
        s=s.trim();int ans=0;
        for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);
            if(ch!=' ') ans++;
            else break;
        }
        return ans;
    }
}*/
class Solution {
    public int lengthOfLastWord(String s) {
        return s.trim().length() - s.trim().lastIndexOf(" ") - 1;
    }
}