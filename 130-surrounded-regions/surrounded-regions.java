class Solution {

    void dfs(int r,int c,char[][] board){
        if(r<0 ||c<0 ||r>=board.length || c>=board[0].length || board[r][c] != 'O'){
            return;
        }
        //mark as safe
        board[r][c]='#';

        //all 4 directions

        dfs(r+1,c,board);
        dfs(r-1,c,board);
        dfs(r,c-1,board);
        dfs(r,c+1,board);

    }
    public void solve(char[][] board) {
        int m=board.length;
        int n=board[0].length;

//left and right borders
        for(int r=0;r<m;r++){
            dfs( r,0,board);
            dfs(r,n-1,board);
        }

//  top and bottom borders
        for(int c=0;c<n;c++){
            dfs(0,c,board);
            dfs(m-1,c,board);
        }

        for(int r=0;r<m;r++){
            for(int c=0;c<n;c++){
                 if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                } else if (board[r][c] == '#') {
                    board[r][c] = 'O';
                }
            }
        }

    }
}