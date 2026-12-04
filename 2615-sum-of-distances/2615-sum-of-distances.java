class Solution {
    public long[] distance(int[] nums) {

        int n = nums.length;

        long[] ans = new long[n];

        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(nums[i], k -> new ArrayList<>())
               .add(i);
        }
        for (List<Integer> indices : map.values()) {

            int m = indices.size();
            long[] prefix = new long[m + 1];

            for (int i = 0; i < m; i++) {
                prefix[i + 1] = prefix[i] + indices.get(i);
            }
            for (int i = 0; i < m; i++) {

                long current = indices.get(i);
                long left = current * i - prefix[i];
                long right =
                    (prefix[m] - prefix[i + 1])
                    - current * (m - i - 1);

                ans[(int) current] = left + right;
            }
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna