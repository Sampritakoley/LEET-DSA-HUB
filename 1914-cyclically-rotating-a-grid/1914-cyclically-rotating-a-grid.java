
import java.util.*;

class Solution {
    public int[][] rotateGrid(int[][] grid, int k) {

        int m = grid.length;
        int n = grid[0].length;

        int layers = Math.min(m, n) / 2;

        for (int layer = 0; layer < layers; layer++) {

            List<int[]> positions = new ArrayList<>();
            List<Integer> values = new ArrayList<>();

            int top = layer;
            int bottom = m - 1 - layer;
            int left = layer;
            int right = n - 1 - layer;
            for (int j = left; j <= right; j++) {
                positions.add(new int[]{top, j});
                values.add(grid[top][j]);
            }
            for (int i = top + 1; i <= bottom; i++) {
                positions.add(new int[]{i, right});
                values.add(grid[i][right]);
            }
            for (int j = right - 1; j >= left; j--) {
                positions.add(new int[]{bottom, j});
                values.add(grid[bottom][j]);
            }
            for (int i = bottom - 1; i > top; i--) {
                positions.add(new int[]{i, left});
                values.add(grid[i][left]);
            }

            int len = values.size();
            int shift = k % len;
            for (int i = 0; i < len; i++) {

                int[] pos = positions.get(i);

                grid[pos[0]][pos[1]] =
                    values.get((i + shift) % len);
            }
        }

        return grid;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna