/*class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int i=0,j=0;
        int ans=call(text1,text2,i,j);
        return ans;
    }
    public static int call(String text1,String text2,int i,int j){

        if(i==text1.length() || j==text2.length()) return 0;
        else if(text1.charAt(i)==text2.charAt(j)) return 1+call(text1,text2,i+1,j+1);
        else return Math.max(call(text1,text2,i+1,j),call(text1,text2,i,j+1));
    }
}*/
class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int i=0,j=0;
        int[][] check=new int[text1.length()][text2.length()];
        for(int k = 0; k< check.length; k++) {
            Arrays.fill(check[k], -1);
        }
        return call(text1,text2,i,j,check);
    }
    public static int call(String text1,String text2,int i,int j,int[][] check){
        if(i==text1.length()||j==text2.length()) return 0;
        else if(check[i][j]!=-1) return check[i][j];
        else if(text1.charAt(i)==text2.charAt(j)) check[i][j]= 1+call(text1,text2,i+1,j+1,check);
        else check[i][j]= Math.max(call(text1,text2,i+1,j,check),call(text1,text2,i,j+1,check));
        return check[i][j];
    }
}