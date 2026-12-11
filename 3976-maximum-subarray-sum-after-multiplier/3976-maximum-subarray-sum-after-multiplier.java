
class Solution {

    public long maxSubarraySum(int[] nums, int k) {

        long NEG = Long.MIN_VALUE / 4;
        long dp0 = 0;
        long dp1 = NEG;
        long dp2 = NEG;
        long dp3 = NEG;

        long ans = NEG;

        for (int num : nums) {

            long x = num;
            long p0 = dp0;
            long p1 = dp1;
            long p2 = dp2;
            long p3 = dp3;
            dp0 = Math.max(p0, 0) + x;
            dp1 = Math.max(Math.max(p0, p1),0) + x * k;
            dp2 = Math.max(Math.max(p0, p2),0) + x / k;
            dp3 = Math.max(Math.max(p1, p2),p3) + x;
            ans = Math.max(ans,Math.max(Math.max(dp0, dp1),Math.max(dp2, dp3)));
        }

        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna