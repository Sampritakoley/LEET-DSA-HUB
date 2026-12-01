
class Solution {
    public boolean areSimilar(int[][] mat, int k) {

        int m = mat.length;
        int n = mat[0].length;

        k = k % n;

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                int shiftedCol;

                if (i % 2 == 0) {
                    shiftedCol = (j + k) % n;
                } else {
                    shiftedCol = (j - k + n) % n;
                }

                if (mat[i][j] != mat[i][shiftedCol]) {
                    return false;
                }
            }
        }

        return true;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna