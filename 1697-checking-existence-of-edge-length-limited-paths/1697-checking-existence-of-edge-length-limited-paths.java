
class Solution {

    int[] parent;
    int[] rank;

    public boolean[] distanceLimitedPathsExist(
        int n,
        int[][] edgeList,
        int[][] queries
    ) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        Arrays.sort(edgeList,
            (a, b) -> Integer.compare(a[2], b[2])
        );
        int[][] sortedQueries = new int[queries.length][4];

        for (int i = 0; i < queries.length; i++) {

            sortedQueries[i][0] = queries[i][0];
            sortedQueries[i][1] = queries[i][1];
            sortedQueries[i][2] = queries[i][2];
            sortedQueries[i][3] = i;
        }
        Arrays.sort(sortedQueries,
            (a, b) -> Integer.compare(a[2], b[2])
        );

        boolean[] answer = new boolean[queries.length];

        int edgeIndex = 0;
        for (int[] query : sortedQueries) {

            int p = query[0];
            int q = query[1];
            int limit = query[2];
            int originalIndex = query[3];
            while (
                edgeIndex < edgeList.length &&
                edgeList[edgeIndex][2] < limit
            ) {

                int u = edgeList[edgeIndex][0];
                int v = edgeList[edgeIndex][1];

                union(u, v);

                edgeIndex++;
            }
            answer[originalIndex] =find(p) == find(q);
        }

        return answer;
    }
    private int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }
    private void union(int x, int y) {

        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return;
        }

        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        }
        else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        }
        else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna