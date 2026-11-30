class Solution {
    int paths=0;
    int[][] dp;

    int  solve(int row,int col){
        if(row==0 && col==0){
            return 1;
        }
        if(row<0 ||col<0 ){
            return  0;
        }
        if( dp[row][col] !=-1){
            return dp[row][col];
        }
         dp[row][col] =solve( row-1,col) + solve(row,col-1);

         return dp[row][col];
    }
    public int uniquePaths(int m, int n) {
            dp=new int[m][n];
            for(int i=0;i<m;i++){
                Arrays.fill(dp[i],-1);
            }

            paths=solve(m-1,n-1);
            return paths;
    }
}