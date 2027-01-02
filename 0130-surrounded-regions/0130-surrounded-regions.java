class Solution {

    public void solve(char[][] board) {

        int rows = board.length;
        int cols = board[0].length;

        // First and last column
        for (int i = 0; i < rows; i++) {

            if (board[i][0] == 'O') {
                dfs(board, i, 0);
            }

            if (board[i][cols - 1] == 'O') {
                dfs(board, i, cols - 1);
            }
        }

        // First and last row
        for (int j = 0; j < cols; j++) {

            if (board[0][j] == 'O') {
                dfs(board, 0, j);
            }

            if (board[rows - 1][j] == 'O') {
                dfs(board, rows - 1, j);
            }
        }

        // Convert remaining O to X
        // Restore safe cells from # to O

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {

                if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
                else if (board[i][j] == '#') {
                    board[i][j] = 'O';
                }
            }
        }
    }

    public void dfs(char[][] board, int row, int col) {

        // Boundary and visited conditions
        if (row < 0 || col < 0 ||
            row >= board.length ||
            col >= board[0].length ||
            board[row][col] != 'O') {

            return;
        }

        // Mark safe region
        board[row][col] = '#';

        // Explore four directions
        dfs(board, row - 1, col); // Up
        dfs(board, row + 1, col); // Down
        dfs(board, row, col - 1); // Left
        dfs(board, row, col + 1); // Right
    }
}