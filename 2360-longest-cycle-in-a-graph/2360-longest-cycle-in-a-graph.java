
class Solution {

    public int longestCycle(int[] edges) {

        int n = edges.length;
        int[] visitTime = new int[n];

        int timer = 1;
        int answer = -1;

        for (int i = 0; i < n; i++) {
            if (visitTime[i] != 0) {
                continue;
            }

            int current = i;
            int startTime = timer;
            while (current != -1 && visitTime[current] == 0) {

                visitTime[current] = timer++;

                current = edges[current];
            }
            if (current != -1 &&
                visitTime[current] >= startTime) {

                int cycleLength = timer - visitTime[current];

                answer = Math.max(answer, cycleLength);
            }
        }

        return answer;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna