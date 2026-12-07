import java.util.*;

class Solution {
    private List<int[]>[] adj;
    private int[][] up;
    private int[] depth;
    private long[] dist;
    private int LOG;

    public int[] findMedian(int n, int[][] edges, int[][] queries) {
        adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
        for (int[] e : edges) {
            adj[e[0]].add(new int[]{e[1], e[2]});
            adj[e[1]].add(new int[]{e[0], e[2]});
        }

        LOG = 1;
        while ((1 << LOG) <= n) LOG++;
        up = new int[n][LOG];
        depth = new int[n];
        dist = new long[n];

        // BFS to compute depth, dist, and parent table
        Queue<Integer> q = new LinkedList<>();
        q.offer(0);
        boolean[] visited = new boolean[n];
        visited[0] = true;
        Arrays.fill(depth, -1);
        depth[0] = 0;
        up[0][0] = -1;

        while (!q.isEmpty()) {
            int u = q.poll();
            for (int[] nei : adj[u]) {
                int v = nei[0], w = nei[1];
                if (!visited[v]) {
                    visited[v] = true;
                    depth[v] = depth[u] + 1;
                    dist[v] = dist[u] + w;
                    up[v][0] = u;
                    q.offer(v);
                }
            }
        }

        // Build binary lifting table
        for (int j = 1; j < LOG; j++) {
            for (int i = 0; i < n; i++) {
                up[i][j] = (up[i][j - 1] == -1) ? -1 : up[up[i][j - 1]][j - 1];
            }
        }

        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            ans[i] = solve(queries[i][0], queries[i][1]);
        }
        return ans;
    }

    private int solve(int u, int v) {
        if (u == v) return u;
        int lca = getLCA(u, v);
        long total = dist[u] + dist[v] - 2 * dist[lca];

        // Check if median is on the u -> lca leg
        if (2 * (dist[u] - dist[lca]) >= total) {
            int cur = u;
            for (int j = LOG - 1; j >= 0; j--) {
                int anc = up[cur][j];
                if (anc != -1 && depth[anc] >= depth[lca]) {
                    // Check if moving up still keeps prefix < half
                    if (2 * (dist[u] - dist[anc]) < total) {
                        cur = anc;
                    }
                }
            }
            return up[cur][0];
        } else {
            // Median is on the lca -> v leg
            int cur = v;
            for (int j = LOG - 1; j >= 0; j--) {
                int anc = up[cur][j];
                if (anc != -1 && depth[anc] > depth[lca]) {
                    // Check if moving up satisfies prefix >= half
                    if (2 * (dist[u] + dist[anc] - 2 * dist[lca]) >= total) {
                        cur = anc;
                    }
                }
            }
            return cur;
        }
    }

    private int getLCA(int u, int v) {
        if (depth[u] < depth[v]) {
            int tmp = u; u = v; v = tmp;
        }
        int diff = depth[u] - depth[v];
        for (int j = 0; j < LOG; j++) {
            if ((diff & (1 << j)) != 0) {
                u = up[u][j];
            }
        }
        if (u == v) return u;
        for (int j = LOG - 1; j >= 0; j--) {
            if (up[u][j] != up[v][j]) {
                u = up[u][j];
                v = up[v][j];
            }
        }
        return up[u][0];
    }
}