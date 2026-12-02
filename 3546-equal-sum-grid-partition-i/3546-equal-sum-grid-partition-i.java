
class Solution {
    public boolean canPartitionGrid(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        long total = 0;
        for (int[] row : grid) {
            for (int num : row) {
                total += num;
            }
        }

        if (total % 2 != 0) {
            return false;
        }
        long top = 0;

        for (int i = 0; i < m - 1; i++) {

            for (int j = 0; j < n; j++) {
                top += grid[i][j];
            }

            if (top == total - top) {
                return true;
            }
        }
        long left = 0;

        for (int j = 0; j < n - 1; j++) {

            for (int i = 0; i < m; i++) {
                left += grid[i][j];
            }

            if (left == total - left) {
                return true;
            }
        }

        return false;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna