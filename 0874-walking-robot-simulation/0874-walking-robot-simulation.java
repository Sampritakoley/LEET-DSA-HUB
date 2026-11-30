
import java.util.*;

class Solution {
    public int robotSim(int[] commands, int[][] obstacles) {
        Set<Long> set = new HashSet<>();

        for (int[] obstacle : obstacles) {
            long key = (long) obstacle[0] * 60001 + obstacle[1];
            set.add(key);
        }
        int[] dx = {0, 1, 0, -1};
        int[] dy = {1, 0, -1, 0};

        int x = 0;
        int y = 0;
        int dir = 0;

        int maxDist = 0;

        for (int cmd : commands) {
            if (cmd == -2) {
                dir = (dir + 3) % 4;
            }
            else if (cmd == -1) {
                dir = (dir + 1) % 4;
            }
            else {
                for (int i = 0; i < cmd; i++) {

                    int nx = x + dx[dir];
                    int ny = y + dy[dir];

                    long key = (long) nx * 60001 + ny;
                    if (set.contains(key)) {
                        break;
                    }

                    x = nx;
                    y = ny;
                    maxDist = Math.max(
                        maxDist,
                        x * x + y * y
                    );
                }
            }
        }

        return maxDist;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna