class Solution {
    int[][] dp;  
    
    int solve(String w1,String w2,int l1,int l2){
       
        if(l1 < 0 ){
            return l2+1;
        }
        if(l2<0){
            return l1+1;
        }
         if(dp[l1][l2] !=-1){
            return dp[l1][l2];
        }

        if(w1.charAt(l1) == w2.charAt(l2)){
           dp[l1][l2] =solve(w1,w2,l1-1,l2-1);
           return dp[l1][l2];
        }

        int delete =1+solve(w1,w2,l1-1,l2);
        int replace=1+solve(w1,w2,l1-1,l2-1);
        int insert = 1+solve(w1,w2,l1,l2-1);

         dp[l1][l2]= Math.min(Math.min(delete,replace),insert);
         return dp[l1][l2];
    }

    public int minDistance(String word1, String word2) {
        int l1=word1.length();
        int l2=word2.length();
        dp=new int[l1][l2];
        for(int i=0;i<l1;i++){
            Arrays.fill(dp[i],-1);
        }

      int  minop=solve(word1,word2,l1-1,l2-1);
       return minop;
    }
}