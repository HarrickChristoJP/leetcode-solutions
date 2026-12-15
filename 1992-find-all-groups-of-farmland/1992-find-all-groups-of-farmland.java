class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length,n = land[0].length;
        List<int[]> list = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    int bottom = i,right = j;
                    while (bottom < m && land[bottom][j] == 1)bottom++;
                    while (right < n && land[i][right] == 1)right++;
                    bottom--;right--;
                    list.add(new int[]{i, j, bottom, right});
                    for (int r = i; r <= bottom; r++) {
                        for (int c = j; c <= right; c++) {
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }
        return list.toArray(new int[list.size()][]);
    }
}