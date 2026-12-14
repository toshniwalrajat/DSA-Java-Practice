
class Solution {

    public int lastStoneWeightII(int[] stones) {

        int n = stones.length;

        // Calculate total weight
        int total = 0;

        for (int stone : stones) {
            total += stone;
        }

        // We only need to find a subset
        // whose sum is as close as possible to total / 2
        int target = total / 2;

        // Create DP array
        boolean[][] dp = new boolean[n + 1][target + 1];

        // Sum 0 is always possible
        for (int i = 0; i <= n; i++) {
            dp[i][0] = true;
        }

        // Traverse all stones
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= target; j++) {

                // Do not take the current stone
                dp[i][j] = dp[i - 1][j];

                // Take the current stone if possible
                if (stones[i - 1] <= j) {

                    dp[i][j] = dp[i][j] ||
                        dp[i - 1][j - stones[i - 1]];
                }
            }
        }

        // Find the largest possible subset sum
        // that is less than or equal to target
        for (int j = target; j >= 0; j--) {

            if (dp[n][j]) {

                // Minimum remaining stone weight
                return total - 2 * j;
            }
        }

        return 0;
    }
}
