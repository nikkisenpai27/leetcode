import java.util.ArrayList;
import java.util.List;

class Solution {
    private List<Integer>[] children;
    private int[] baseTime;

    @SuppressWarnings("unchecked")
    public long finishTime(int n, int[][] edges, int[] baseTime) {
        this.children = new ArrayList[n];
        this.baseTime = baseTime;

        for (int i = 0; i < n; i++) {
            children[i] = new ArrayList<>();
        }
        for (int[] e : edges) {
            children[e[0]].add(e[1]);
        }

        return dfs(0);
    }

    private long dfs(int u) {
        if (children[u].isEmpty()) {
            return baseTime[u];
        }

        long earliest = Long.MAX_VALUE;
        long latest = Long.MIN_VALUE;

        for (int v : children[u]) {
            long ft = dfs(v);
            if (ft < earliest) earliest = ft;
            if (ft > latest) latest = ft;
        }

        long ownDuration = (latest - earliest) + baseTime[u];
        return latest + ownDuration;
    }
}