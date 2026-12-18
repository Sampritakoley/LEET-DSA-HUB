
class Solution {

    public int maxNumEdgesToRemove(int n, int[][] edges) {

        DSU alice = new DSU(n);
        DSU bob = new DSU(n);

        int removable = 0;
        for (int[] edge : edges) {

            int type = edge[0];
            int u = edge[1];
            int v = edge[2];

            if (type == 3) {

                boolean a = alice.union(u, v);
                boolean b = bob.union(u, v);
                if (!a && !b) {
                    removable++;
                }
            }
        }
        for (int[] edge : edges) {

            int type = edge[0];
            int u = edge[1];
            int v = edge[2];

            if (type == 1) {

                if (!alice.union(u, v)) {
                    removable++;
                }
            }
        }
        for (int[] edge : edges) {

            int type = edge[0];
            int u = edge[1];
            int v = edge[2];

            if (type == 2) {

                if (!bob.union(u, v)) {
                    removable++;
                }
            }
        }
        if (alice.components != 1 ||
            bob.components != 1) {

            return -1;
        }

        return removable;
    }
    class DSU {

        int[] parent;
        int[] size;
        int components;

        DSU(int n) {

            parent = new int[n + 1];
            size = new int[n + 1];

            components = n;

            for (int i = 1; i <= n; i++) {

                parent[i] = i;
                size[i] = 1;
            }
        }
        int find(int x) {

            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }

            return parent[x];
        }
        boolean union(int u, int v) {

            int rootU = find(u);
            int rootV = find(v);
            if (rootU == rootV) {
                return false;
            }
            if (size[rootU] < size[rootV]) {

                int temp = rootU;
                rootU = rootV;
                rootV = temp;
            }

            parent[rootV] = rootU;
            size[rootU] += size[rootV];

            components--;

            return true;
        }
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna