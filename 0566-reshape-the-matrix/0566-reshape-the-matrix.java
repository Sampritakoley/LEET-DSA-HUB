
class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {

        int m = mat.length;
        int n = mat[0].length;

        if ((long) m * n != (long) r * c) {
            return mat;
        }

        int[][] result = new int[r][c];

        for (int index = 0; index < m * n; index++) {
            int oldRow = index / n;
            int oldCol = index % n;
            int newRow = index / c;
            int newCol = index % c;

            result[newRow][newCol] = mat[oldRow][oldCol];
        }

        return result;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna