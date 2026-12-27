class Solution {
    public int countUnguarded(int m, int n, int[][] guards, int[][] walls) { 
         int[][] grid = new int[m][n];

        // 1 = Guard, 2 = Wall, 3 = Guarded
        for (int[] g : guards) {
            grid[g[0]][g[1]] = 1;
        }
        for (int[] w : walls) {
            grid[w[0]][w[1]] = 2;
        }

        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

          for(int[] g: guards){
             for(int[] d: dirs){
                int nx=g[0]+d[0];
                int ny=g[1]+d[1];

                while(nx >=0 && ny >= 0 && nx < m && ny < n  && grid[nx][ny] !=2 && grid[nx][ny] != 1){
                    //make as guardcell
                    grid[nx][ny]=3;

                    nx=nx + d[0];
                    ny=ny + d[1];
                }
            }
          }
          
           int unguardcell=0;

           for(int i=0;i<m;i++){
             for(int j=0;j<n;j++){
                if(grid[i][j] == 0){
                    unguardcell++;
                }
             }
           }
        return unguardcell;
    }
}