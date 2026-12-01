
class Solution {
    public boolean judgeCircle(String moves) {
        int right = 0, left = 0;
        int up = 0, down = 0;

        for (char c : moves.toCharArray()) {
            switch (c) {
                case 'R': right++; break;
                case 'L': left++; break;
                case 'U': up++; break;
                case 'D': down++; break;
            }
        }

        return right == left && up == down;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna