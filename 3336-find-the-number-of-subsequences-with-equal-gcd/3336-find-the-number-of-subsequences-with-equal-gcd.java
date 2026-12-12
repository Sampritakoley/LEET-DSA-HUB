class Solution {

    private static final int MOD = 1_000_000_007;

    public int subsequencePairCount(int[] nums) {

        int maxVal = 0;

        for (int num : nums) {
            maxVal = Math.max(maxVal, num);
        }

        int[][] dp = new int[maxVal + 1][maxVal + 1];
        dp[0][0] = 1;

        for (int x : nums) {

            int[][] next = new int[maxVal + 1][maxVal + 1];

            for (int g1 = 0; g1 <= maxVal; g1++) {

                for (int g2 = 0; g2 <= maxVal; g2++) {

                    if (dp[g1][g2] == 0) {
                        continue;
                    }

                    int ways = dp[g1][g2];
                    next[g1][g2] = (int) (
                        (next[g1][g2] + (long) ways) % MOD
                    );
                    int newGcd1 = gcd(g1, x);

                    next[newGcd1][g2] = (int) ((next[newGcd1][g2] + (long) ways) % MOD);
                    int newGcd2 = gcd(g2, x);

                    next[g1][newGcd2] = (int) (
                        (next[g1][newGcd2] + (long) ways) % MOD
                    );
                }
            }

            dp = next;
        }
        int ans = 0;

        for (int g = 1; g <= maxVal; g++) {
            ans = (int) (
                (ans + (long) dp[g][g]) % MOD
            );
        }

        return ans;
    }

    private int gcd(int a, int b) {

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna