
import java.util.Arrays;

class Solution {

    static int solve(int[] nums, int index, int[] dp) {

        // Base case: No houses left
        if (index >= nums.length) {
            return 0;
        }

        // If already calculated, return stored answer
        if (dp[index] != -1) {
            return dp[index];
        }

        // Case 1: Include the current house
        // Skip the next house
        int includeAns = nums[index] + solve(nums, index + 2, dp);

        // Case 2: Exclude the current house
        // Move to the next house
        int excludeAns = solve(nums, index + 1, dp);

        // Take the maximum of both choices
        int finalAns = Math.max(includeAns, excludeAns);

        // Store the answer
        dp[index] = finalAns;

        return finalAns;
    }

    public int rob(int[] nums) {

        int n = nums.length;

        // Initialize DP array with -1
        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        int index = 0;

        return solve(nums, index, dp);
    }
}
