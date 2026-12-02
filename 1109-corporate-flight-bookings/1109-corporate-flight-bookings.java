
class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {

        int[] diff = new int[n];
        for (int[] booking : bookings) {

            int first = booking[0] - 1;
            int last = booking[1] - 1;
            int seats = booking[2];

            diff[first] += seats;

            if (last + 1 < n) {
                diff[last + 1] -= seats;
            }
        }
        int[] answer = new int[n];

        answer[0] = diff[0];

        for (int i = 1; i < n; i++) {
            answer[i] = answer[i - 1] + diff[i];
        }

        return answer;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna