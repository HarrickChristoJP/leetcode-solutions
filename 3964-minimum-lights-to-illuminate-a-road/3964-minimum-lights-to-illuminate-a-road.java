class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int l = Math.max(0, i - v),r = Math.min(n - 1, i + v);
                diff[l]++;
                diff[r + 1]--;
            }
        }
        int sum = 0,count = 0,ans = 0;
        for (int i = 0; i < n; i++) {
            sum += diff[i];
            if (sum == 0) {
                count++;
            } else {
                ans += (count + 2) / 3;
                count = 0;
            }
        }
        ans += (count + 2) / 3;
        return ans;
    }
}
