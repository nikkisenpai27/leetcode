class Solution {
    // Union-Find parent array
    private int[] parent;

    // Find with path compression
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            // If they are already in the same group, the request is successful
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            // Check if merging the two groups would violate any restriction
            boolean canMerge = true;
            for (int[] restriction : restrictions) {
                int r1 = find(restriction[0]);
                int r2 = find(restriction[1]);

                // If the restriction is between the two groups being merged, it's invalid
                if ((r1 == rootU && r2 == rootV) || (r1 == rootV && r2 == rootU)) {
                    canMerge = false;
                    break;
                }
            }

            if (canMerge) {
                // Merge the groups
                parent[rootU] = rootV;
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}