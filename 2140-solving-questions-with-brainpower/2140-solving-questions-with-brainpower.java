
class Solution {
    public long mostPoints(int[][] questions) {

        int n = questions.length;

        long[] dp = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {

            int points = questions[i][0];
            int brainpower = questions[i][1];
            int next = i + brainpower + 1;
            long solve = points;
            if (next < n) {
                solve += dp[next];
            }
            long skip = dp[i + 1];
            dp[i] = Math.max(solve, skip);
        }

        return dp[0];
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna