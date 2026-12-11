class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        if(s.length() > t.length()) return false;
        int i=0, j=0, m=s.length();
        for(int k=0;k<t.length();k++){
            char ch=t.charAt(k);
            if(s.charAt(i)==(ch)) i++;
            i=Math.max(i, j+1);
            if(s.charAt(j)==(ch)) j++;
            if(i==m || j==m) return true;
        }
        return false;
    }
}