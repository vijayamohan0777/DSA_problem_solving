class Solution {
    public boolean canPartition(int[] nums) {
        int total = 0;
        for (int n : nums) {
            total += n;
        }
        if (total % 2 != 0) {
            return false;
        }

        int target = total / 2;
    
        Boolean[][] dp = new Boolean[nums.length][target + 1];
        
        return solve(nums, 0, target, dp);
    }

    private boolean solve(int[] nums, int index, int target, Boolean[][] dp) {
        if (target == 0) return true;
        if (index >= nums.length || target < 0) return false;

        
        if (dp[index][target] != null) {
            return dp[index][target];
        }

        boolean pick = solve(nums, index + 1, target - nums[index], dp);
        if (pick == true) return true;
        boolean skip = solve(nums, index + 1, target, dp);

    
        dp[index][target] = pick || skip;
        return dp[index][target];
    }
}