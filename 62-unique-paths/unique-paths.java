class Solution {
    int[][] dp;
    int solve(int r, int c){
        if(r<0 || c<0){
            return 0;
        }
        if(r==0 && c==0){
            return 1;
        }
        if(dp[r][c] !=-1){
            return dp[r][c];
        }

        dp[r][c]= solve(r-1,c) + solve(r,c-1);
        return dp[r][c];
    }
    public int uniquePaths(int m, int n) {
        int paths=0;
        dp=new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }
        paths= solve(m-1, n-1);
        return paths;
    }
}