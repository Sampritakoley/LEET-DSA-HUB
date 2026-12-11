class Solution {
    long[][][][] ways;
    long[][][][] total;
    boolean[][][][] visited;
    String s;
    int n;
    public long totalWaviness(long num1, long num2) {
        return calculate(num2) - calculate(num1 - 1);
    }
    private long calculate(long x) {
        if (x <= 0) {
            return 0;
        }
        s = String.valueOf(x);
        n = s.length();
        ways = new long[n][11][11][2];
        total = new long[n][11][11][2];
        visited = new boolean[n][11][11][2];
        return dfs(0, -1, -1, true)[1];
    }
    private long[] dfs(int pos,int prev2,int prev1,boolean tight) {
        if (pos == n) {
            return new long[]{1, 0};
        }
        int t = tight ? 1 : 0;
        int p2 = prev2 + 1;
        int p1 = prev1 + 1;
        if (visited[pos][p2][p1][t]) {
            return new long[]{
                ways[pos][p2][p1][t],
                total[pos][p2][p1][t]
            };
        }
        visited[pos][p2][p1][t] = true;
        long count = 0;
        long waviness = 0;
        int maxDigit = tight? s.charAt(pos) - '0': 9;
        for (int d = 0; d <= maxDigit; d++) {
            int newPrev2 = prev2;
            int newPrev1 = prev1;
            int contribution = 0;
            if (prev1 == -1 && d == 0) {
                newPrev2 = -1;
                newPrev1 = -1;
            } else if (prev1 == -1) {
                newPrev1 = d;
            } else if (prev2 == -1) {
                newPrev2 = prev1;
                newPrev1 = d;
            } else {
                if ((prev1 > prev2 && prev1 > d) ||
                    (prev1 < prev2 && prev1 < d)) {
                    contribution = 1;
                }
                newPrev2 = prev1;
                newPrev1 = d;
            }
            boolean nextTight =tight && (d == maxDigit);
            long[] child = dfs(pos + 1,newPrev2,newPrev1,nextTight);
            count += child[0];
            waviness += child[1]+ contribution * child[0];
        }
        ways[pos][p2][p1][t] = count;
        total[pos][p2][p1][t] = waviness;
        return new long[]{count, waviness};
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna