
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int a = 0, b = 0;

        for (int j = 0; j < t.length(); j++) {

            if (b < s.length() && s.charAt(b) == t.charAt(j)) {
                b++;
            }

            b = Math.max(b, a + 1);

            if (a < s.length() && s.charAt(a) == t.charAt(j)) {
                a++;
            }

            if (b >= s.length()) return true;
        }

        return false;
    }
}
