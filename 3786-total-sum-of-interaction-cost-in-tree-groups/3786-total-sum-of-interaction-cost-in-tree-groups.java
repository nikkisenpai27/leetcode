class Solution {
    private List<List<Integer>> adj;
    private int[] group;
    private int[] totalCount;
    private long ans;

    public long interactionCosts(int n, int[][] edges, int[] group) {
        this.group = group;
        this.adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        // Count total nodes per group (group labels 1..20)
        totalCount = new int[21];
        for (int g : group) {
            totalCount[g]++;
        }

        ans = 0;
        dfs(0, -1);
        return ans;
    }

    // Returns an array where cnt[g] = number of nodes of group g in subtree of u
    private int[] dfs(int u, int parent) {
        int[] cnt = new int[21];
        cnt[group[u]] = 1;

        for (int v : adj.get(u)) {
            if (v == parent) continue;
            int[] childCnt = dfs(v, u);

            // For edge (u, v), contribution = childCnt[g] * (totalCount[g] - childCnt[g])
            for (int g = 1; g <= 20; g++) {
                if (childCnt[g] > 0) {
                    ans += (long) childCnt[g] * (totalCount[g] - childCnt[g]);
                }
            }

            // Merge child counts into current node
            for (int g = 1; g <= 20; g++) {
                cnt[g] += childCnt[g];
            }
        }

        return cnt;
    }
}