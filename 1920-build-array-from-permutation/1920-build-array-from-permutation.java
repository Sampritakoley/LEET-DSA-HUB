
class Solution {
    public int[] buildArray(int[] nums) {

        int n = nums.length;
        for (int i = 0; i < n; i++) {

            int originalIndex = nums[i] % n;

            int newValue = nums[originalIndex] % n;

            nums[i] += n * newValue;
        }
        for (int i = 0; i < n; i++) {
            nums[i] /= n;
        }

        return nums;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna