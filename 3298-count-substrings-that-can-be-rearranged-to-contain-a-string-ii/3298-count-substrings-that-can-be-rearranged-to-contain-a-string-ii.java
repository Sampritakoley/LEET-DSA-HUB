
class Solution {
    public long validSubstringCount(String word1, String word2) {

        int n = word1.length();
        int m = word2.length();

        if (m > n) return 0;

        int[] need = new int[26];
        int[] window = new int[26];
        for (char ch : word2.toCharArray()) {
            need[ch - 'a']++;
        }

        int left = 0;
        int matched = 0;

        long ans = 0;

        for (int right = 0; right < n; right++) {
            char ch = word1.charAt(right);

            if (window[ch - 'a'] < need[ch - 'a']) {
                matched++;
            }

            window[ch - 'a']++;
            while (matched == m) {
                ans += n - right;
                char leftChar = word1.charAt(left);

                if (window[leftChar - 'a'] <=
                    need[leftChar - 'a']) {

                    matched--;
                }

                window[leftChar - 'a']--;
                left++;
            }
        }

        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna