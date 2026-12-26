
import java.util.Arrays;

class Solution {

    public int[] successfulPairs(int[] spells, int[] potions, long success) {

        Arrays.sort(potions);

        int n = spells.length;
        int m = potions.length;

        int[] result = new int[n];

        for (int i = 0; i < n; i++) {

            long required = (success + spells[i] - 1) / spells[i];

            int low = 0;
            int high = m;
            while (low < high) {

                int mid = low + (high - low) / 2;

                if (potions[mid] >= required) {
                    high = mid;
                } else {
                    low = mid + 1;
                }
            }

            result[i] = m - low;
        }

        return result;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna