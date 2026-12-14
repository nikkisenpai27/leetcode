class Solution {
    private List<Integer>[] adj;
    private int[] val;
    private int[] down;
    private int[] ans;

    public int[] maxSubgraphScore(int n, int[][] edges, int[] good) {
        adj = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int[] edge : edges) {
            adj[edge[0]].add(edge[1]);
            adj[edge[1]].add(edge[0]);
        }

        val = new int[n];
        for (int i = 0; i < n; i++) {
            val[i] = (good[i] == 1) ? 1 : -1;
        }

        down = new int[n];
        ans = new int[n];

        dfsDown(0, -1);
        ans[0] = down[0];
        dfsUp(0, -1);

        return ans;
    }

    // Computes best subgraph score in u's subtree containing u
    private void dfsDown(int u, int parent) {
        int score = val[u];
        for (int v : adj[u]) {
            if (v == parent) continue;
            dfsDown(v, u);
            if (down[v] > 0) {
                score += down[v];
            }
        }
        down[u] = score;
    }

    // Reroot from u to each child v to find best full-tree connected subgraph containing v
    private void dfsUp(int u, int parent) {
        for (int v : adj[u]) {
            if (v == parent) continue;
            int contribFromV = Math.max(0, down[v]);
            int bestThroughUWithoutV = ans[u] - contribFromV;
            ans[v] = down[v] + Math.max(0, bestThroughUWithoutV);
            dfsUp(v, u);
        }
    }
}