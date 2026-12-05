
class Solution {

    public int profitableSchemes(int n,int minProfit,int[] group,int[] profit) {

        int MOD = 1_000_000_007;

        int[][] dp = new int[n + 1][minProfit + 1];
        dp[0][0] = 1;
        for (int i = 0; i < group.length; i++) {

            int g = group[i];
            int pr = profit[i];
            for (int members = n; members >= g; members--) {

                for (int p = minProfit; p >= 0; p--) {

                    int previousProfit = Math.max(0, p - pr);

                    dp[members][p] = (
                        dp[members][p] +
                        dp[members - g][previousProfit]
                    ) % MOD;
                }
            }
        }
        int ans = 0;

        for (int members = 0; members <= n; members++) {

            ans = (ans + dp[members][minProfit]) % MOD;
        }

        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna