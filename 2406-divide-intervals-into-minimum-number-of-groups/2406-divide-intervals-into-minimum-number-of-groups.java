
import java.util.*;

class Solution {

    public int minGroups(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> 
            Integer.compare(a[0], b[0])
        );
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        int maxGroups = 0;
        for (int[] interval : intervals) {

            int start = interval[0];
            int end = interval[1];
            while (!minHeap.isEmpty() &&
                   minHeap.peek() < start) {

                minHeap.poll();
            }
            minHeap.offer(end);
            maxGroups = Math.max(maxGroups, minHeap.size());
        }

        return maxGroups;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna