
class Solution {

    Map<List<Integer>, Integer> memo = new HashMap<>();

    public int shoppingOffers(
        List<Integer> price,
        List<List<Integer>> special,
        List<Integer> needs
    ) {
        return dfs(price, special, needs);
    }

    private int dfs(
        List<Integer> price,
        List<List<Integer>> special,
        List<Integer> needs
    ) {
        if (memo.containsKey(needs)) {
            return memo.get(needs);
        }
        int minCost = 0;

        for (int i = 0; i < needs.size(); i++) {
            minCost += needs.get(i) * price.get(i);
        }
        for (List<Integer> offer : special) {

            List<Integer> remaining = new ArrayList<>();
            boolean valid = true;

            for (int i = 0; i < needs.size(); i++) {

                int newNeed = needs.get(i) - offer.get(i);

                if (newNeed < 0) {
                    valid = false;
                    break;
                }

                remaining.add(newNeed);
            }
            if (!valid) {
                continue;
            }
            int offerCost = offer.get(needs.size());

            int totalCost = offerCost +
                dfs(price, special, remaining);

            minCost = Math.min(minCost, totalCost);
        }
        memo.put(new ArrayList<>(needs), minCost);

        return minCost;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna