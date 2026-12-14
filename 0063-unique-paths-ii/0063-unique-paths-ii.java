
class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {

        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        // If starting cell is blocked
        if (obstacleGrid[0][0] == 1) {
            return 0;
        }

        // Create DP array
        int[][] dp = new int[m][n];

        // Starting position
        dp[0][0] = 1;

        // Traverse the grid
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // If obstacle found
                if (obstacleGrid[i][j] == 1) {
                    dp[i][j] = 0;
                }

                else if (i == 0 && j == 0) {
                    dp[i][j] = 1;
                }

                else {

                    int up = 0;
                    int left = 0;

                    // Check top cell
                    if (i > 0) {
                        up = dp[i - 1][j];
                    }

                    // Check left cell
                    if (j > 0) {
                        left = dp[i][j - 1];
                    }

                    // Total ways
                    dp[i][j] = up + left;
                }
            }
        }

        // Return destination value
        return dp[m - 1][n - 1];
    }
}
