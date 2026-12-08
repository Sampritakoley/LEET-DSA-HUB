
class Solution {

    private static final long MOD = 1_000_000_007L;

    public int zigZagArrays(int n, int l, int r) {

        int m = r - l + 1;
        int size = 2 * m;
        if (n == 1) {
            return m;
        }
        long[][] T = new long[size][size];

        for (int x = 0; x < m; x++) {
            for (int y = x + 1; y < m; y++) {
                T[y][m + x] = 1;
            }
            for (int y = 0; y < x; y++) {
                T[m + y][x] = 1;
            }
        }

        long[] dp = new long[size];

        for (int i = 0; i < size; i++) {
            dp[i] = 1;
        }
        long exp = n - 1;

        while (exp > 0) {

            if ((exp & 1) == 1) {
                dp = multiply(T, dp);
            }

            T = multiply(T, T);

            exp >>= 1;
        }

        long ans = 0;

        for (long ways : dp) {
            ans = (ans + ways) % MOD;
        }

        return (int) ans;
    }
    private long[] multiply(long[][] mat, long[] vec) {

        int size = vec.length;

        long[] result = new long[size];

        for (int i = 0; i < size; i++) {

            long sum = 0;

            for (int j = 0; j < size; j++) {

                sum = (sum + mat[i][j] * vec[j]) % MOD;
            }

            result[i] = sum;
        }

        return result;
    }

    private long[][] multiply(long[][] A, long[][] B) {

        int size = A.length;

        long[][] result = new long[size][size];

        for (int i = 0; i < size; i++) {

            for (int k = 0; k < size; k++) {

                if (A[i][k] == 0) {
                    continue;
                }

                for (int j = 0; j < size; j++) {

                    result[i][j] = (
                        result[i][j] +
                        A[i][k] * B[k][j]
                    ) % MOD;
                }
            }
        }

        return result;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna