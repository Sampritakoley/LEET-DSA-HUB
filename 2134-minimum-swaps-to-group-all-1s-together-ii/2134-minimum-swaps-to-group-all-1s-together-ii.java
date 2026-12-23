class Solution {
    public int minSwaps(int[] nums) {

        int n = nums.length;
        int ones = 0;

        for (int num : nums) {
            if (num == 1) {
                ones++;
            }
        }
        if (ones == 0 || ones == n) {
            return 0;
        }
        int count = 0;

        for (int i = 0; i < ones; i++) {
            count += nums[i];
        }

        int maxOnes = count;
        for (int i = 0; i < n; i++) {
            count -= nums[i];
            count += nums[(i + ones) % n];

            maxOnes = Math.max(maxOnes, count);
        }

        return ones - maxOnes;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna