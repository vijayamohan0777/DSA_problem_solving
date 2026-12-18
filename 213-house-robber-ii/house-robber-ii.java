class Solution {

     
      int solve(int[] nums,int left, int right){ 
        int older=0,oldest=0;
        int current=0;
        for(int i=left;i<=right;i++){
            current=Math.max(nums[i]+oldest,older);
            oldest=older;
            older=current;
        }
        return current;
     }
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        int rob1=solve(nums,0,n-2);
        int rob2=solve(nums,1,n-1);
        return Math.max(rob1,rob2);
    }
}



//  int[]dp=new int[right+1];
        //  if (left==0){
        //  dp[0]=0;
        //  dp[1]=nums[left];
        //  }else{
        //     dp[0]=0;
        //     dp[left]=nums[left];
        //  }
        //  for(int i=left+2;i<=right;i++){
        //     dp[i]=Math.max(nums[i-1] + dp[i-2] , dp[i-1]);
        //  }
        //  return dp[right];