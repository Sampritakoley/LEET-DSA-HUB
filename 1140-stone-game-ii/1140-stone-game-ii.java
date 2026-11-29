class Solution {
    public int stoneGameII(int[] piles) {
        int n = piles.length;
        int[] suffix = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + piles[i];
        }
        Integer[][] dp = new Integer[n][n + 1];
        return solve(piles, 0, 1, suffix, dp);
    }
    private int solve(int[] piles, int i, int M,int[] suffix, Integer[][] dp) {
        int n = piles.length;
        if (i >= n) {
            return 0;
        }
        if (2 * M >= n - i) {
            return suffix[i];
        }
        if (dp[i][M] != null) {
            return dp[i][M];
        }
        int maxStones = 0;
        for (int X = 1; X <= 2 * M; X++) {
            int newM = Math.max(M, X);
            int currentScore =suffix[i] - solve(piles, i + X, newM, suffix, dp);
            maxStones = Math.max(maxStones, currentScore);
        }
        return dp[i][M] = maxStones;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna