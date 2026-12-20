class Solution {

    public int maxTotalFruits(int[][] fruits, int startPos, int k) {

        int left = 0;
        long sum = 0;
        long answer = 0;

        for (int right = 0; right < fruits.length; right++) {
            sum += fruits[right][1];
            while (left <= right &&
                   minSteps(
                       fruits[left][0],
                       fruits[right][0],
                       startPos
                   ) > k) {

                sum -= fruits[left][1];
                left++;
            }
            answer = Math.max(answer, sum);
        }

        return (int) answer;
    }

    private int minSteps(int left, int right, int startPos) {
        if (right <= startPos) {
            return startPos - left;
        }
        if (left >= startPos) {
            return right - startPos;
        }
        int leftDistance = startPos - left;
        int rightDistance = right - startPos;

        int goLeftFirst =2 * leftDistance + rightDistance;

        int goRightFirst =leftDistance + 2 * rightDistance;

        return Math.min(goLeftFirst, goRightFirst);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna