class Solution {

    public boolean circularArrayLoop(int[] nums) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {

            int slow = i;
            int fast = i;

            boolean direction = nums[i] > 0;

            while (true) {
                slow = next(nums, slow, direction);
                if (slow == -1) break;
                fast = next(nums, fast, direction);

                if (fast == -1) break;
                fast = next(nums, fast, direction);

                if (fast == -1) break;
                if (slow == fast) {
                    return true;
                }
            }
        }

        return false;
    }

    private int next(int[] nums, int i, boolean direction) {
        if ((nums[i] > 0) != direction) {
            return -1;
        }

        int n = nums.length;

        int nextIndex = ((i + nums[i]) % n + n) % n;
        if (nextIndex == i) {
            return -1;
        }

        return nextIndex;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna