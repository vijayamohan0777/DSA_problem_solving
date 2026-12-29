class Solution {
    public int[] findBall(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[] ans = new int[n];

        for (int c = 0; c < n; c++) {
            int col = c;
            for (int r = 0; r < m; r++) {
                int nc = col + grid[r][col];

                if (nc < 0 || nc >= n || grid[r][col] != grid[r][nc]) {
                    col = -1;
                    break;
                }
                col = nc;
            }
            ans[c] = col;
        }
        return ans;
    }
}