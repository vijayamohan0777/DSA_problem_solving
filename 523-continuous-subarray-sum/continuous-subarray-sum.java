class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        
        int runsum=0;
        Map<Integer,Integer> map=new HashMap<>();
        //<remainder,index>
        map.put(0,-1);

        for(int i=0; i<nums.length ;i++){
            runsum+=nums[i];
          if(map.containsKey(runsum % k )){
             if(i - map.get(runsum % k) >=2){
                return true;
             }
          }else{
          map.put(runsum % k,i);
          }
        }
        return false;
    }
}