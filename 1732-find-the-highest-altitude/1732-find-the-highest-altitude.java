
class Solution {
    public int largestAltitude(int[] gain) {

        int current = 0;
        int maxAltitude = 0;

        for (int i = 0; i < gain.length; i++) {

            current += gain[i];

            maxAltitude = Math.max(maxAltitude, current);
        }

        return maxAltitude;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna