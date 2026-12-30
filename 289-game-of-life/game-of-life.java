class Solution {
    public void gameOfLife(int[][] board) {
        int m = board.length;
        int n = board[0].length;

        int[][] dirs = {
                { -1, -1 }, { -1, 0 }, { -1, 1 },
                { 0, -1 }, { 0, 1 },
                { 1, -1 }, { 1, 0 }, { 1, 1 }
        };

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                
                int count = 0;
                for (int i = 0; i < 8; i++) {
                    int nr = r + dirs[i][0];
                    int nc = c + dirs[i][1];

                    if (nr >= 0 && nc >= 0 && nr < m && nc < n && (board[nr][nc] == 1 || board[nr][nc] == 2)) {
                        count++;
                    }
                }

                if (board[r][c] == 0) {

                    if (count == 3) {
                        board[r][c] = 3;
                    }

                } else if (board[r][c] == 1) {

                    if (count < 2 || count > 3) {
                        board[r][c] = 2;
                    }
                }
                
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 2) {
                    board[i][j] = 0;
                } else if (board[i][j] == 3) {
                    board[i][j] = 1;
                }
            }
        }

    }
}