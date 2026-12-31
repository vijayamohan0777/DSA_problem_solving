class Solution {
    public int[] findBall(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[] ans = new int[n];

        for (int startCol = 0; startCol < n; startCol++) {
            int col = startCol;
            for (int r = 0; r < m; r++) {
                int nextCol = col + grid[r][col];

                // Stuck if hitting left/right wall OR forming a V-shape with neighbor
                if (nextCol < 0 || nextCol >= n || grid[r][col] != grid[r][nextCol]) {
                    col = -1;
                    break;
                }
                col = nextCol;
            }
            ans[startCol] = col;
        }

        return ans;
    }
}