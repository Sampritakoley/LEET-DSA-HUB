
class Solution {
    public int numSteps(String s) {

        int steps = 0;
        int carry = 0;

        for (int i = s.length() - 1; i > 0; i--) {

            int bit = (s.charAt(i) - '0') + carry;

            if (bit == 1) {
                steps += 2;
                carry = 1;
            } else {
                steps += 1;
            }
        }

        return steps + carry;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna