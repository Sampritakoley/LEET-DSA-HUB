
class Solution {
    public int longestValidSubstring(String word, List<String> forbidden) {

        Set<String> set = new HashSet<>(forbidden);

        int left = 0;
        int ans = 0;

        int n = word.length();

        for (int right = 0; right < n; right++) {

            for (int len = 1; len <= 10 && len <= right - left + 1; len++) {

                int start = right - len + 1;

                String sub = word.substring(start, right + 1);
                if (set.contains(sub)) {
                    left = start + 1;
                    break;
                }
            }
            ans = Math.max(ans, right - left + 1);
        }

        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna