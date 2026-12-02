
class Solution {

    public boolean canPartitionGrid(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        long total = 0;

        for (int[] row : grid) {
            for (int x : row) {
                total += x;
            }
        }
        Map<Integer, Integer> top = new HashMap<>();
        Map<Integer, Integer> bottom = new HashMap<>();

        for (int[] row : grid) {
            for (int x : row) {
                bottom.put(x, bottom.getOrDefault(x, 0) + 1);
            }
        }

        long topSum = 0;

        for (int i = 0; i < m - 1; i++) {

            for (int j = 0; j < n; j++) {
                int x = grid[i][j];

                top.put(x, top.getOrDefault(x, 0) + 1);

                bottom.put(x, bottom.get(x) - 1);
                if (bottom.get(x) == 0) {
                    bottom.remove(x);
                }

                topSum += x;
            }

            long bottomSum = total - topSum;

            if (topSum == bottomSum) return true;

            long diff = Math.abs(topSum - bottomSum);

            if (topSum > bottomSum) {
                if (canRemove(grid, 0, i, 0, n - 1,
                              diff, top)) {
                    return true;
                }
            } else {
                if (canRemove(grid, i + 1, m - 1, 0, n - 1,
                              diff, bottom)) {
                    return true;
                }
            }
        }
        Map<Integer, Integer> left = new HashMap<>();
        Map<Integer, Integer> right = new HashMap<>();

        for (int[] row : grid) {
            for (int x : row) {
                right.put(x, right.getOrDefault(x, 0) + 1);
            }
        }

        long leftSum = 0;

        for (int j = 0; j < n - 1; j++) {

            for (int i = 0; i < m; i++) {
                int x = grid[i][j];

                left.put(x, left.getOrDefault(x, 0) + 1);

                right.put(x, right.get(x) - 1);
                if (right.get(x) == 0) {
                    right.remove(x);
                }

                leftSum += x;
            }

            long rightSum = total - leftSum;

            if (leftSum == rightSum) return true;

            long diff = Math.abs(leftSum - rightSum);

            if (leftSum > rightSum) {
                if (canRemove(grid, 0, m - 1, 0, j,
                              diff, left)) {
                    return true;
                }
            } else {
                if (canRemove(grid, 0, m - 1, j + 1, n - 1,
                              diff, right)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean canRemove(
        int[][] grid,
        int r1, int r2,
        int c1, int c2,
        long diff,
        Map<Integer, Integer> freq
    ) {

        int height = r2 - r1 + 1;
        int width = c2 - c1 + 1;

        if (height == 1 && width == 1) {
            return false;
        }

        if (height == 1) {
            return freq.getOrDefault((int) diff, 0) > 0 &&
                   (grid[r1][c1] == diff ||
                    grid[r1][c2] == diff);
        }

        if (width == 1) {
            return freq.getOrDefault((int) diff, 0) > 0 &&
                   (grid[r1][c1] == diff ||
                    grid[r2][c1] == diff);
        }

        return freq.getOrDefault((int) diff, 0) > 0;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna