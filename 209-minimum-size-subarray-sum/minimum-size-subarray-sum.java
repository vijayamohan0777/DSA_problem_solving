class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min=Integer.MAX_VALUE;
        // for(int i=0;i<nums.length;i++){
        //     int sum=0;
        //     for(int j=i;j<nums.length;j++){
        //         sum+=nums[j];
        //         if(sum >=target){
        //            min=Math.min(min,j-i+1);
        //            break;
        //         }
        //     }
        // }

        int left=0;
        int sum=0;
        for(int right=0;right<nums.length;right++){
            sum+=nums[right];
          while(sum>=target){
             min=Math.min(min,right-left+1);
                sum-=nums[left];
                left++;
           }
        }  
        return min==Integer.MAX_VALUE ? 0 : min;
    }
}