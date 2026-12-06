
class Solution {

    int ans = Integer.MAX_VALUE;

    public int tilingRectangle(int n, int m) {
        if (n > m) {
            int temp = n;
            n = m;
            m = temp;
        }
        if (n == m) {
            return 1;
        }

        int[] heights = new int[n];

        dfs(heights, n, m, 0);

        return ans;
    }

    private void dfs(int[] heights, int n, int m, int count) {
        if (count >= ans) {
            return;
        }
        int minHeight = m;
        int leftmost = -1;

        for (int i = 0; i < n; i++) {

            if (heights[i] < minHeight) {
                minHeight = heights[i];
                leftmost = i;
            }
        }
        if (leftmost == -1) {
            ans = Math.min(ans, count);
            return;
        }
        int width = 0;

        while (leftmost + width < n &&
               heights[leftmost + width] == minHeight) {

            width++;
        }
        int maxSize = Math.min(width, m - minHeight);
        for (int size = maxSize; size >= 1; size--) {
            for (int j = leftmost; j < leftmost + size; j++) {
                heights[j] += size;
            }
            dfs(heights, n, m, count + 1);
            for (int j = leftmost; j < leftmost + size; j++) {
                heights[j] -= size;
            }
        }
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna