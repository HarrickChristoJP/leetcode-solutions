class Solution {
    public String sortSentence(String s) {
        String[] words = s.split(" ");
        String[] ans = new String[words.length];
        for (String word : words) {
            int pos = word.charAt(word.length() - 1) - '0';
            ans[pos - 1] = word.substring(0, word.length() - 1);
        }
        return String.join(" ", ans);
    }
}