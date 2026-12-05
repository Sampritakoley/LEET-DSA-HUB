
class Solution {

    public boolean judgePoint24(int[] cards) {

        List<Double> nums = new ArrayList<>();

        for (int card : cards) {
            nums.add((double) card);
        }

        return solve(nums);
    }

    private boolean solve(List<Double> nums) {
        if (nums.size() == 1) {
            return Math.abs(nums.get(0) - 24.0) < 1e-6;
        }
        for (int i = 0; i < nums.size(); i++) {

            for (int j = i + 1; j < nums.size(); j++) {

                double a = nums.get(i);
                double b = nums.get(j);
                List<Double> remaining = new ArrayList<>();

                for (int k = 0; k < nums.size(); k++) {

                    if (k != i && k != j) {
                        remaining.add(nums.get(k));
                    }
                }
                List<Double> results = new ArrayList<>();

                results.add(a + b);
                results.add(a - b);
                results.add(b - a);
                results.add(a * b);

                if (Math.abs(b) > 1e-6) {
                    results.add(a / b);
                }

                if (Math.abs(a) > 1e-6) {
                    results.add(b / a);
                }
                for (double result : results) {

                    remaining.add(result);

                    if (solve(remaining)) {
                        return true;
                    }
                    remaining.remove(remaining.size() - 1);
                }
            }
        }

        return false;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna