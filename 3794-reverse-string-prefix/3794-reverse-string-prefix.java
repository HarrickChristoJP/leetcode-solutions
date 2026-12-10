class Solution {
    public String reversePrefix(String s, int k) {
        StringBuilder str=new StringBuilder(s.substring(0,k));
        StringBuilder s1=new StringBuilder(s.substring(k));
        str.reverse();
        str.append(s1);
        return str.toString();
    }
}