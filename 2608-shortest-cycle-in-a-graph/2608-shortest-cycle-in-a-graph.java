
class Solution {

    public int findShortestCycle(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        int answer = Integer.MAX_VALUE;
        for (int start = 0; start < n; start++) {

            int[] dist = new int[n];
            int[] parent = new int[n];

            Arrays.fill(dist, -1);
            Arrays.fill(parent, -1);

            Queue<Integer> queue = new LinkedList<>();

            queue.offer(start);
            dist[start] = 0;
            while (!queue.isEmpty()) {

                int node = queue.poll();

                for (int neighbor : graph.get(node)) {
                    if (dist[neighbor] == -1) {

                        dist[neighbor] = dist[node] + 1;

                        parent[neighbor] = node;

                        queue.offer(neighbor);
                    }
                    else if (neighbor != parent[node]) {

                        int cycleLength =dist[node] + dist[neighbor] + 1;

                        answer = Math.min(answer,cycleLength);
                    }
                }
            }
        }
        return answer == Integer.MAX_VALUE ? -1 : answer;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna