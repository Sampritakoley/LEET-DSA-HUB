class Solution {
    public int[] decrypt(int[] code, int k) {

        int n = code.length;
        int[] result = new int[n];

        if (k == 0) {
            return result;
        }

        int windowSum = 0;
        if (k > 0) {
            for (int i = 1; i <= k; i++) {
                windowSum += code[i % n];
            }
        } else {
            for (int i = 1; i <= -k; i++) {
                windowSum += code[(n - i) % n];
            }
        }
        for (int i = 0; i < n; i++) {

            result[i] = windowSum;

            if (k > 0) {
                windowSum -= code[(i + 1) % n];
                windowSum += code[(i + k + 1) % n];

            } else {
                windowSum -= code[(i + k + n) % n];
                windowSum += code[i];
            }
        }

        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna