import java.util.Arrays;

class Solution {
    public int rob(int[] nums) {
        int index = nums.length - 1;
        int[] dp = new int[index + 1];

        Arrays.fill(dp, -1);

        return func(index, nums, dp);
    }

    public int func(int ind, int[] nums, int[] dp) {

        // Base cases
        if (ind == 0) {
            return nums[0];
        }

        if (ind < 0) {
            return 0;
        }

        // Check already calculated answer
        if (dp[ind] != -1) {
            return dp[ind];
        }

        // Pick current house
        int pick = func(ind - 2, nums, dp) + nums[ind];

        // Skip current house
        int notPick = func(ind - 1, nums, dp);

        int ans = Math.max(pick, notPick);

        return dp[ind] = ans;
    }
}