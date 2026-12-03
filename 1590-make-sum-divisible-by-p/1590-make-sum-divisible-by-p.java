class Solution {
    public int minSubarray(int[] nums, int p) {

        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        int target = (int)(totalSum % p);
        if (target == 0) {
            return 0;
        }

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        long prefixSum = 0;
        int minLength = nums.length;

        for (int i = 0; i < nums.length; i++) {

            prefixSum += nums[i];

            int currentRemainder = (int)(prefixSum % p);

            int needed = (currentRemainder - target + p) % p;

            if (map.containsKey(needed)) {

                int length = i - map.get(needed);

                minLength = Math.min(minLength, length);
            }
            map.put(currentRemainder, i);
        }
        return minLength == nums.length ? -1 : minLength;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna