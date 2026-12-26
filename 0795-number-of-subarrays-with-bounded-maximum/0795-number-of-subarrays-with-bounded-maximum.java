
class Solution {

    public int numSubarrayBoundedMax(int[] nums, int left, int right) {

        return countAtMost(nums, right)
             - countAtMost(nums, left - 1);
    }

    private int countAtMost(int[] nums, int limit) {

        int left = 0;
        int count = 0;

        for (int right = 0; right < nums.length; right++) {
            while (left <= right && nums[right] > limit) {
                left = right + 1;
            }
            count += right - left + 1;
        }

        return count;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna