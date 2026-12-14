
class Solution {

    public int minPathSum(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        // Create DP array
        int[][] dp = new int[m][n];

        // Traverse the grid
        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                // Starting cell
                if (i == 0 && j == 0) {
                    dp[i][j] = grid[i][j];
                }

                else {

                    int up = Integer.MAX_VALUE;
                    int left = Integer.MAX_VALUE;

                    // Check top cell
                    if (i > 0) {
                        up = dp[i - 1][j];
                    }

                    // Check left cell
                    if (j > 0) {
                        left = dp[i][j - 1];
                    }

                    // Add current cell and minimum previous path
                    dp[i][j] = grid[i][j] + Math.min(up, left);
                }
            }
        }

        // Return minimum sum at destination
        return dp[m - 1][n - 1];
    }
}
