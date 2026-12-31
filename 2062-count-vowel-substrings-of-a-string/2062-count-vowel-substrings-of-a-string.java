class Solution {
    public int countVowelSubstrings(String word) {
        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            int[] freq = new int[5];
            int distinct = 0;
            for (int j = i; j < word.length(); j++) {
                char ch = word.charAt(j);
                int idx = "aeiou".indexOf(ch);
                if (idx == -1) break;
                if (freq[idx] == 0) {
                    distinct++;
                }
                freq[idx]++;
                if (distinct == 5) {
                    count++;
                }
            }
        }
        return count;
    }
}