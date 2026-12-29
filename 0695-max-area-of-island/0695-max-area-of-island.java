class Solution {
    public int maxAreaOfIsland(int[][] grid) {


                int m = grid.length;
        int n = grid[0].length;

        int maxArea = 0;

        // Traverse entire grid
        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                // Found land
                if (grid[i][j] == 1) {

                    // Calculate current island area
                    int area = dfs(grid, i, j);

                    // Update maximum area
                    maxArea = Math.max(maxArea, area);
                }
            }
        }

        return maxArea;
    }

    public static int dfs(int[][] grid, int i, int j) {

        // Boundary and water checking
        if (i < 0 || j < 0 ||
            i >= grid.length ||
            j >= grid[0].length ||
            grid[i][j] == 0) {

            return 0;
        }

        // Mark visited
        grid[i][j] = 0;

        // Explore four directions
        int up = dfs(grid, i - 1, j);

        int down = dfs(grid, i + 1, j);

        int left = dfs(grid, i, j - 1);

        int right = dfs(grid, i, j + 1);

        // Current cell + connected land cells
        return 1 + up + down + left + right;
 
        
    }
}