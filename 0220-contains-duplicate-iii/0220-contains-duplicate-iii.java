import java.util.*;

class Solution {
    public boolean containsNearbyAlmostDuplicate(
        int[] nums, int indexDiff, int valueDiff) {

        if (indexDiff <= 0 || valueDiff < 0) {
            return false;
        }

        TreeMap<Integer, Integer> map = new TreeMap<>();

        for (int i = 0; i < nums.length; i++) {
            if (i > indexDiff) {
                int old = nums[i - indexDiff - 1];

                map.put(old, map.get(old) - 1);

                if (map.get(old) == 0) {
                    map.remove(old);
                }
            }
            long lower = (long) nums[i] - valueDiff;
            long upper = (long) nums[i] + valueDiff;

            Integer candidate = map.ceilingKey(
                (int) Math.max(Integer.MIN_VALUE, lower)
            );
            if (candidate != null && candidate <= upper) {
                return true;
            }
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna