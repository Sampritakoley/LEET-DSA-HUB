
class Solution {

    public List<String> twoEditWords(String[] queries, String[] dictionary) {

        List<String> result = new ArrayList<>();

        for (String query : queries) {

            for (String word : dictionary) {

                int diff = 0;

                for (int i = 0; i < query.length(); i++) {

                    if (query.charAt(i) != word.charAt(i)) {
                        diff++;
                    }
                    if (diff > 2) {
                        break;
                    }
                }

                if (diff <= 2) {
                    result.add(query);
                    break;
                }
            }
        }

        return result;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna