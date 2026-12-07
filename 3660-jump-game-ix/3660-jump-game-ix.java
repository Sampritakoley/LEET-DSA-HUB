
class Solution {
    public int[] maxValue(int[] nums) {

        int n = nums.length;

        int[] preMax = new int[n];
        int[] ans = new int[n];
        preMax[0] = nums[0];

        for (int i = 1; i < n; i++) {
            preMax[i] = Math.max(preMax[i - 1], nums[i]);
        }
        int sufMin = Integer.MAX_VALUE;
        for (int i = n - 1; i >= 0; i--) {
            if (preMax[i] > sufMin) {

                ans[i] = ans[i + 1];

            } else {

                ans[i] = preMax[i];
            }
            sufMin = Math.min(sufMin, nums[i]);
        }

        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna