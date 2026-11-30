class Solution {
    public int concatenatedBinary(int n) {

        long MOD = 1_000_000_007;
        long result = 0;
        int bits = 0;

        for (int i = 1; i <= n; i++) {

            if ((i & (i - 1)) == 0) {
                bits++;
            }

            result = ((result << bits) + i) % MOD;
        }

        return (int) result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna