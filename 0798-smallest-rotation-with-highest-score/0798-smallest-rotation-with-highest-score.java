
class Solution {
    public int bestRotation(int[] nums) {

        int n = nums.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {

            int x = nums[i];

            if (x == 0) continue;

            int start = (i - x + 1 + n) % n;
            int end = i;

            diff[start]++;

            diff[end + 1]--;

            if (start > end) {
                diff[0]++;
                diff[n]--;
            }
        }

        int bad = 0;
        int maxScore = -1;
        int ans = 0;

        for (int k = 0; k < n; k++) {

            bad += diff[k];

            int score = n - bad;

            if (score > maxScore) {
                maxScore = score;
                ans = k;
            }
        }

        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna