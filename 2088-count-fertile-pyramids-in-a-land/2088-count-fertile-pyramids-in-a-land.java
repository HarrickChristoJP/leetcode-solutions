class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid, 0, 1) + count(grid, grid.length - 1, -1);
    }
    private int count(int[][] grid, int start, int step) {
        int cols = grid[0].length;
        int[] previous = new int[cols + 2];
        int[] current = new int[cols + 2];
        int total = 0;
        for (int row = start; row >= 0 && row < grid.length; row += step) {
            for (int col = 1; col <= cols; col++) {
                if (grid[row][col - 1] == 0) {
                    current[col] = 0;
                    continue;
                }

                int height = Math.min(previous[col], Math.min(previous[col - 1], previous[col + 1]));
                current[col] = height + 1;
                total += height;
            }
            int[] swap = previous;
            previous = current;
            current = swap;
        }
        return total;
    }
}