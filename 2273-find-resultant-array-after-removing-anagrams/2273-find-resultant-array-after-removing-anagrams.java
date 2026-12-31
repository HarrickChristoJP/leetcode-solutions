class Solution {
    public List<String> removeAnagrams(String[] words) {
        List<String> ans = new ArrayList<>();
        String prev = "";
        for (String word : words) {
            char[] arr = word.toCharArray();
            Arrays.sort(arr);
            String curr = new String(arr);
            if (!curr.equals(prev)) {
                ans.add(word);
                prev = curr;
            }
        }
        return ans;
    }
}