class Solution {
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder(s);
        int n = s.length();
        for (int i = 1; i < n; i += 2) {
            int shift = str.charAt(i) - '0';
            char ch = (char)(str.charAt(i - 1) + shift);
            str.setCharAt(i, ch);
        }
        return str.toString();
    }
}