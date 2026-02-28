import java.util.LinkedList;
import java.util.Queue;

class _994_rotten_orange {
    public int orangesRotting(int[][] grid) {
        // Initialize variables to count fresh oranges and track minutes
        int freshCount = 0, minutes = 0;

        // Create a queue to perform BFS
        Queue<int[]> q = new LinkedList<>();
        int row = grid.length; // Number of rows in the grid
        int col = grid[0].length; // Number of columns in the grid

        // Traverse the grid to count fresh oranges and add rotten oranges to the queue
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (grid[i][j] == 2) {
                    // If the orange is rotten, add its position to the queue
                    q.add(new int[]{i, j});
                } else if (grid[i][j] == 1) {
                    // If the orange is fresh, increment the fresh count
                    freshCount++;
                }
            }
        }

        // Directions for adjacent cells (down, right, left, up)
        int[][] direction = {{1, 0}, {0, 1}, {0, -1}, {-1, 0}};

        // Perform BFS until there are no more rotten oranges to process
        while (!q.isEmpty() && freshCount > 0) {
            minutes++; // Increment the minute counter for each level of BFS
            int size = q.size(); // Get the current size of the queue

            // Process all rotten oranges at the current minute
            for (int i = 0; i < size; i++) {
                int[] cell = q.poll(); // Get the position of the rotten orange
                int x = cell[0];
                int y = cell[1];

                // Check all four possible directions
                for (int[] d : direction) {
                    int nx = x + d[0]; // New x position
                    int ny = y + d[1]; // New y position

                    // Check if the new position is within bounds and is a fresh orange
                    if (nx >= 0 && ny >= 0 && nx < row && ny < col && grid[nx][ny] == 1) {
                        grid[nx][ny] = 2; // Rot the fresh orange
                        freshCount--; // Decrement the fresh orange count
                        q.add(new int[]{nx, ny}); // Add the newly rotten orange to the queue
                    }
                }
            }
        }

        // If there are no fresh oranges left, return the minutes taken; otherwise, return -1
        return (freshCount == 0) ? minutes : -1;
    }

    public static void main(String[] args) {
        _994_rotten_orange solution = new _994_rotten_orange();

        // Example grid
        int[][] grid1 = {
            {2, 1, 1},
            {1, 1, 0},
            {0, 1, 1}
        };

        int result1 = solution.orangesRotting(grid1);
        System.out.println("Time taken for all oranges to rot (grid1): " + result1); // Expected output: 4

        // Another example grid
        int[][] grid2 = {
            {0, 2}
        };

        int result2 = solution.orangesRotting(grid2);
        System.out.println("Time taken for all oranges to rot (grid2): " + result2); // Expected output: 0

        // Another example grid with no fresh oranges
        int[][] grid3 = {
            {1, 0, 2},
            {0, 1, 1},
            {0, 0, 0}
        };

        int result3 = solution.orangesRotting(grid3);
        System.out.println("Time taken for all oranges to rot (grid3): " + result3); // Expected output: -1
    }
}