
class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int ans = 0;

        // Top-facing pyramids
        int[] next = new int[n];

        for (int i = m - 1; i >= 0; i--) {
            int[] curr = new int[n];

            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    continue;
                }

                curr[j] = 1;

                if (i + 1 < m && j > 0 && j < n - 1) {
                    curr[j] += Math.min(
                        next[j - 1],
                        Math.min(next[j], next[j + 1])
                    );
                }

                ans += curr[j] - 1;
            }

            next = curr;
        }

        // Inverse pyramids
        next = new int[n];

        for (int i = 0; i < m; i++) {
            int[] curr = new int[n];

            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    continue;
                }

                curr[j] = 1;

                if (i > 0 && j > 0 && j < n - 1) {
                    curr[j] += Math.min(
                        next[j - 1],
                        Math.min(next[j], next[j + 1])
                    );
                }

                ans += curr[j] - 1;
            }

            next = curr;
        }

        return ans;
    }
}
