// Leetcode 130: Surrounded Regions

import java.util.*;

public class _130_surrounded_region {

    public static void main(String[] args) {
        // Sample test input
        char[][] board = {
            {'X', 'X', 'X', 'X'},
            {'X', 'O', 'O', 'X'},
            {'X', 'X', 'O', 'X'},
            {'X', 'O', 'X', 'X'}
        };

        solve(board);

        // Print updated board
        for (char[] row : board) {
            System.out.println(Arrays.toString(row));
        }
    }

    // Main logic to solve the surrounded regions problem
    public static void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;

        int[][] vis = new int[m][n];  // Visited matrix

        // Directions: up, right, down, left
        int[] dx = {1, 0, -1, 0};
        int[] dy = {0, 1, 0, -1};

        // Step 1: Traverse all 'O's on the left and right borders
        for (int i = 0; i < m; i++) {
            if (board[i][0] == 'O' && vis[i][0] == 0) {
                dfs(board, i, 0, m, n, dx, dy, vis);
            }
            if (board[i][n - 1] == 'O' && vis[i][n - 1] == 0) {
                dfs(board, i, n - 1, m, n, dx, dy, vis);
            }
        }

        // Step 2: Traverse all 'O's on the top and bottom borders
        for (int j = 0; j < n; j++) {
            if (board[0][j] == 'O' && vis[0][j] == 0) {
                dfs(board, 0, j, m, n, dx, dy, vis);
            }
            if (board[m - 1][j] == 'O' && vis[m - 1][j] == 0) {
                dfs(board, m - 1, j, m, n, dx, dy, vis);
            }
        }

        // Step 3: Flip all remaining unvisited 'O's to 'X' (they are surrounded)
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O' && vis[i][j] == 0) {
                    board[i][j] = 'X';
                }
            }
        }
    }

    // DFS traversal to mark safe 'O's (not surrounded)
    public static void dfs(char[][] board, int i, int j, int m, int n,
                           int[] dx, int[] dy, int[][] vis) {

        vis[i][j] = 1;

        for (int k = 0; k < 4; k++) {
            int ni = i + dx[k];
            int nj = j + dy[k];

            if (ni >= 0 && nj >= 0 && ni < m && nj < n) {
                if (board[ni][nj] == 'O' && vis[ni][nj] == 0) {
                    dfs(board, ni, nj, m, n, dx, dy, vis);
                }
            }
        }
    }
}
