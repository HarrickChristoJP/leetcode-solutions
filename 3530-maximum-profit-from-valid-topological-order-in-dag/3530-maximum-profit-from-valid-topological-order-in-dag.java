class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] need = new int[n];
        for (int[] edge : edges) {
            int u = edge[0],v = edge[1];
            need[v] |= (1 << u);
        }
        int size = 1 << n;
        int[] dp = new int[size];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == -1)continue;
            int pos = Integer.bitCount(mask) + 1;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) continue;
                if ((mask & need[i]) == need[i]) {
                    int newMask = mask | (1 << i);

                    dp[newMask] = Math.max(
                        dp[newMask],
                        dp[mask] + score[i] * pos
                    );
                }
            }
        }
        return dp[size - 1];
    }
}