class Solution {

    int atmost(int[] nums,int k){
        int count=0;
        int left=0;
        Map<Integer,Integer> map= new HashMap<>();

        for(int right=0;right<nums.length;right++){
            map.put(nums[right],map.getOrDefault(nums[right],0)+1);
            if(map.size() > k){
                while(map.size() > k){
                    map.put(nums[left],map.getOrDefault(nums[left] ,0)-1);
                    if(map.get(nums[left] )==0){
                        map.remove(nums[left]);
                    }
                    left++;
                }
            }
            count+=right-left+1;
        }
        return count;
    }
    public int subarraysWithKDistinct(int[] nums, int k) {
        // int count=0;
        // for(int i=0;i<nums.length;i++){
        //     Set<Integer> set=new HashSet<>();
        //     for(int j=i;j<nums.length;j++){
        //          set.add(nums[j]);
        //         if(set.size() ==k){
        //         count++;
        //         }
        //         if(set.size() >k){
        //             break;
        //         }
        //     }
        // }
        // return count;
        int exactk = atmost(nums,k)- atmost(nums,k-1);

        return exactk;
    }
}