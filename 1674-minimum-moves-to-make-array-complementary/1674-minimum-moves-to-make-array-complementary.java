
class Solution {
    public int minMoves(int[] nums, int limit) {

        int n = nums.length;

        int[] diff = new int[2 * limit + 2];
        for (int i = 0; i < n / 2; i++) {

            int a = Math.min(nums[i], nums[n - 1 - i]);
            int b = Math.max(nums[i], nums[n - 1 - i]);
            diff[a + 1] -= 1;
            diff[b + limit + 1] += 1;
            diff[a + b] -= 1;
            diff[a + b + 1] += 1;
        }

        int minMoves = n;
        int currentMoves = n;
        for (int target = 2; target <= 2 * limit; target++) {

            currentMoves += diff[target];

            minMoves = Math.min(minMoves, currentMoves);
        }

        return minMoves;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna