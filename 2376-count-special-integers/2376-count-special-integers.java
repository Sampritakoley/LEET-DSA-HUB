
class Solution {

    public int countSpecialNumbers(int n) {
        String s = String.valueOf(n);
        int m = s.length();
        int ans = 0;
        for (int len = 1; len < m; len++) {
            ans += 9 * permutation(9, len - 1);
        }
        boolean[] used = new boolean[10];
        for (int i = 0; i < m; i++) {
            int currentDigit = s.charAt(i) - '0';
            int start = (i == 0) ? 1 : 0;
            for (int d = start; d < currentDigit; d++) {

                if (used[d]) {
                    continue;
                }
                int remainingPositions = m - i - 1;
                int availableDigits = 10 - (i + 1);

                ans += permutation(
                    availableDigits,
                    remainingPositions
                );
            }
            if (used[currentDigit]) {
                return ans;
            }
            used[currentDigit] = true;
        }
        return ans + 1;
    }
    private int permutation(int available, int positions) {

        int result = 1;

        for (int i = 0; i < positions; i++) {
            result *= (available - i);
        }

        return result;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna