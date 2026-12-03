class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        int maxsum=0;
        int left=0;
       int sum=0;
    Set<Integer> set=new HashSet<>();
       for(int right=0;right<nums.length;right++){

        if(set.contains(nums[right])){
              while(set.contains(nums[right])){
                  set.remove(nums[left]);
                  sum-=nums[left];
                  left++;
              }
        }
        set.add(nums[right]);
        sum+=nums[right];
        maxsum=Math.max(maxsum,sum);
       }
       return maxsum;
    }
}