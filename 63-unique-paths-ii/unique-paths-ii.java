class Solution {
    int[][] dp;
   
    int solve(int [][] og,int row, int col){
        //boundrycheck
        if(row<0 || col<0){
            return 0;
        }
        //obstaclecheck
        if(og[row][col] == 1){
            return 0;
        }
         if(row==0 && col==0){
            return  1;
        }
        if(dp[row][col] !=-1){
            return dp[row][col];
        }

        dp[row][col] = solve(og,row-1,col)+solve(og,row,col-1);
        return dp[row][col];
    }
    public int uniquePathsWithObstacles(int[][] og) {
        
        int row=og.length;
        int col=og[0].length;

       dp=new int[row][col];
        int path=0;
         for(int i=0;i<row;i++){
        Arrays.fill(dp[i],-1);
    }
       path= solve(og,row-1,col-1);  
       return path;  
    }
}