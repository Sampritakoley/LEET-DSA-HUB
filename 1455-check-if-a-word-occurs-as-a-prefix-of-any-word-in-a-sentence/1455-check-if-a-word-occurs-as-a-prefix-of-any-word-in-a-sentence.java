class Solution {
    public int isPrefixOfWord(String sentence, String searchWord) {

        String[] words = sentence.split(" ");

        for (int i = 0; i < words.length; i++) {

            if (words[i].startsWith(searchWord)) {
                return i + 1;
            }
        }

        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna