
class Solution {
    public int zigZagArrays(int n, int l, int r) {

        int MOD = 1_000_000_007;

        int m = r - l + 1;
        long[] up = new long[m];
        long[] down = new long[m];
        for (int v = 0; v < m; v++) {
            up[v] = 1;
            down[v] = 1;
        }
        for (int len = 2; len <= n; len++) {

            long[] newUp = new long[m];
            long[] newDown = new long[m];
            long prefix = 0;

            for (int v = 0; v < m; v++) {

                newUp[v] = prefix;

                prefix = (prefix + down[v]) % MOD;
            }
            long suffix = 0;

            for (int v = m - 1; v >= 0; v--) {

                newDown[v] = suffix;

                suffix = (suffix + up[v]) % MOD;
            }
            up = newUp;
            down = newDown;
        }

        long ans = 0;

        for (int v = 0; v < m; v++) {

            ans = (ans + up[v] + down[v]) % MOD;
        }

        return (int) ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna