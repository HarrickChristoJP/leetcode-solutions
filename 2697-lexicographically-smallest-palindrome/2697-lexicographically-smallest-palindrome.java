class Solution {
    public String makeSmallestPalindrome(String s) {
        StringBuilder str=new StringBuilder(s);
        int n=s.length(),left=0,right=n-1;
        while(left<right){
            if(str.charAt(left)<str.charAt(right)) str.setCharAt(right, str.charAt(left));
            else  str.setCharAt(left, str.charAt(right));
            left++;right--;
        }
        return str.toString();


    }
}