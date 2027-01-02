
import java.util.*;

class Solution {

    int[][] directions = {
        {-1, 0},  // Up
        {1, 0},   // Down
        {0, -1},  // Left
        {0, 1}    // Right
    };

    public int shortestBridge(int[][] grid) {

        int n = grid.length;

        Queue<int[]> queue = new LinkedList<>();

        boolean found = false;

        // Step 1: Find the first island using DFS
        for (int i = 0; i < n && !found; i++) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    dfs(grid, i, j, queue);

                    found = true;
                    break;
                }
            }
        }

        // Step 2: BFS to find the second island
        int distance = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                int[] cell = queue.poll();

                int row = cell[0];
                int col = cell[1];

                for (int[] dir : directions) {

                    int newRow = row + dir[0];
                    int newCol = col + dir[1];

                    // Check boundaries
                    if (newRow < 0 || newCol < 0 ||
                        newRow >= n || newCol >= n) {
                        continue;
                    }

                    // Found the second island
                    if (grid[newRow][newCol] == 1) {
                        return distance;
                    }

                    // Visit unvisited water
                    if (grid[newRow][newCol] == 0) {

                        grid[newRow][newCol] = 2;

                        queue.offer(
                            new int[]{newRow, newCol}
                        );
                    }
                }
            }

            distance++;
        }

        return -1;
    }

    // DFS to mark the complete first island
    private void dfs(int[][] grid, int row, int col,
                     Queue<int[]> queue) {

        int n = grid.length;

        // Boundary and visited checks
        if (row < 0 || col < 0 ||
            row >= n || col >= n ||
            grid[row][col] != 1) {

            return;
        }

        // Mark visited
        grid[row][col] = 2;

        // Add first island cell to BFS queue
        queue.offer(new int[]{row, col});

        // Explore four directions
        for (int[] dir : directions) {

            dfs(
                grid,
                row + dir[0],
                col + dir[1],
                queue
            );
        }
    }
}
