class Solution {

        int sum(int[][] mat,int k,int r,int c){
            int sr=0;
            int er=0;
            int sc=0;
            int ec=0;
            int m=mat.length;
            int n=mat[0].length;

           sr=(r-k <=0) ? 0 : r-k;
           er=(r+k >=m) ? m-1 : r+k;

           sc=(c-k <=0) ? 0 : c-k;
           ec=(c+k >=n) ? n-1 : c+k;
        
           int sum=0;
           for(int i=sr;i<=er;i++){
            for(int j=sc;j<=ec;j++){
              sum+=mat[i][j];
            }
           }
           return sum;
        }
    public int[][] matrixBlockSum(int[][] mat, int k) {

        int m=mat.length;
        int n=mat[0].length;
        int[][] ans=new int[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                ans[i][j]=sum(mat,k,i,j);
            }
        }
     return ans;   
    }
}