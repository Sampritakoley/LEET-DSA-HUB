
class Solution {

    public int minimumTimeRequired(int[] jobs, int k) {

        int n = jobs.length;

        int totalMasks = 1 << n;
        int[] sum = new int[totalMasks];

        for (int mask = 1; mask < totalMasks; mask++) {

            int bit = Integer.numberOfTrailingZeros(mask);

            int previousMask = mask & (mask - 1);

            sum[mask] = sum[previousMask] + jobs[bit];
        }

        int INF = Integer.MAX_VALUE / 2;
        int[] dp = new int[totalMasks];

        Arrays.fill(dp, INF);

        dp[0] = 0;
        for (int worker = 1; worker <= k; worker++) {

            int[] curr = new int[totalMasks];

            Arrays.fill(curr, INF);

            for (int mask = 0; mask < totalMasks; mask++) {
                int sub = mask;

                while (true) {

                    int remaining = mask ^ sub;

                    int workload = Math.max(
                        dp[remaining],
                        sum[sub]
                    );

                    curr[mask] = Math.min(
                        curr[mask],
                        workload
                    );

                    if (sub == 0) {
                        break;
                    }

                    sub = (sub - 1) & mask;
                }
            }

            dp = curr;
        }

        return dp[totalMasks - 1];
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna