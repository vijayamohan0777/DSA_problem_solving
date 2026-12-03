class Solution {
    int atmost(int k, int[] nums) {
        int count = 0;
        Map<Integer, Integer> map = new HashMap<>();

        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            map.put(nums[right], map.getOrDefault(nums[right], 0) + 1);

            while (map.size() > k) {
                map.put(nums[left], map.get(nums[left]) - 1);
                if (map.get(nums[left]) == 0) {
                    map.remove(nums[left]);
                }
                left++;
            }
            //number of subarrays count
            count += right - left + 1;
        }
        return count;
    }

    public int subarraysWithKDistinct(int[] nums, int k) {
        //exact k formula
        int ans = atmost(k, nums) - atmost(k - 1, nums);
        return ans;
    }
}