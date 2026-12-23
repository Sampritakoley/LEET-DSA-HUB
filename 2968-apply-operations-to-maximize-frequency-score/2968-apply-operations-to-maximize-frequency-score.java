class Solution {

    public int maxFrequencyScore(int[] nums, long k) {
        Arrays.sort(nums);

        int n = nums.length;
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        int left = 0;
        int ans = 0;
        for (int right = 0; right < n; right++) {
            while (left <= right && getCost(nums, prefix, left, right) > k) {

                left++;
            }
            ans = Math.max(ans, right - left + 1);
        }

        return ans;
    }

    private long getCost(int[] nums,long[] prefix,int left,int right) {
        int mid = left + (right - left) / 2;

        long median = nums[mid];
        long leftSum = prefix[mid] - prefix[left];

        long leftCost =median * (mid - left) - leftSum;
        long rightSum =prefix[right + 1] - prefix[mid + 1];

        long rightCost =rightSum - median * (right - mid);

        return leftCost + rightCost;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna