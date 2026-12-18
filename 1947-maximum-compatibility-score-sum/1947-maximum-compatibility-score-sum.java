
class Solution {

    public int maxCompatibilitySum(int[][] students,
                                   int[][] mentors) {

        int m = students.length;
        int n = students[0].length;
        int[][] score = new int[m][m];

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < m; j++) {

                int count = 0;

                for (int k = 0; k < n; k++) {

                    if (students[i][k] == mentors[j][k]) {
                        count++;
                    }
                }

                score[i][j] = count;
            }
        }
        int totalMasks = 1 << m;

        int[] dp = new int[totalMasks];

        Arrays.fill(dp, Integer.MIN_VALUE);

        dp[0] = 0;
        for (int mask = 0; mask < totalMasks; mask++) {
            int student = Integer.bitCount(mask);
            if (student == m) {
                continue;
            }
            for (int mentor = 0; mentor < m; mentor++) {
                if ((mask & (1 << mentor)) != 0) {
                    continue;
                }
                int newMask = mask | (1 << mentor);
                dp[newMask] = Math.max(dp[newMask],dp[mask] + score[student][mentor]);
            }
        }
        return dp[totalMasks - 1];
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna