
class Solution {

    private int[][][] dp;

    public int removeBoxes(int[] boxes) {

        int n = boxes.length;

        dp = new int[n][n][n + 1];

        return solve(boxes, 0, n - 1, 0);
    }

    private int solve(int[] boxes, int l, int r, int k) {

        if (l > r) {
            return 0;
        }
        while (l < r && boxes[r] == boxes[r - 1]) {
            r--;
            k++;
        }
        if (dp[l][r][k] != 0) {
            return dp[l][r][k];
        }
        int ans = (k + 1) * (k + 1)+ solve(boxes, l, r - 1, 0);
        for (int i = l; i < r; i++) {

            if (boxes[i] == boxes[r]) {

                int score = solve(boxes, l, i, k + 1)
                          + solve(boxes, i + 1, r - 1, 0);

                ans = Math.max(ans, score);
            }
        }

        return dp[l][r][k] = ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna