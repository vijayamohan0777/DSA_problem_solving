// dfs and backtracking
class Solution {
    //   all empty squares
    int total = 0;
    // 4 directions
    int[][] d = { { -1, 0 }, { 0, -1 }, { 0, 1 }, { 1, 0 } };
    int paths = 0;

    void dfs(int[][] grid, int row, int col, int visited) {
        if (grid[row][col] == 2) {
            if (visited == total) {
                paths++;
            }
            return;
        }

        int temp = grid[row][col];

        //mark 
        grid[row][col] = -1;

        //recursive 4 directions
        for (int i = 0; i < 4; i++) {
            int nr = row + d[i][0];
            int nc = col + d[i][1];

            //boundrycheck
            if (nr < 0 || nc < 0 || nr >= grid.length || nc >= grid[0].length
                    || grid[nr][nc] == -1) {
                continue;
            }
            dfs(grid, nr, nc, visited + 1);
        }
        //backtrack unmark the value
        grid[row][col] = temp;
    }

    public int uniquePathsIII(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int startrow = 0;
        int startcol = 0;
        //  include start  robot cell
        int visited = 1;

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (grid[i][j] != -1) {
                    total++;
                }
                if (grid[i][j] == 1) {
                    startrow = i;
                    startcol = j;
                }
            }
        }

        dfs(grid, startrow, startcol, visited);

        return paths;
    }
}