class Solution {
    public int findMaxPathScore(int[][] edges, boolean[] online, long k) {
        int n = online.length;
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        
        int maxCost = 0;
        for (int[] e : edges) {
            graph.get(e[0]).add(new int[]{e[1], e[2]});
            maxCost = Math.max(maxCost, e[2]);
        }
        
        int lo = 0, hi = maxCost, ans = -1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (canReach(graph, online, k, mid, n)) {
                ans = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return ans;
    }
    
    private boolean canReach(List<List<int[]>> graph, boolean[] online, 
                              long k, int threshold, int n) {
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[0] = 0;
        
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> 
            Long.compare(a[0], b[0]));
        pq.offer(new long[]{0, 0}); // {cost, node}
        
        while (!pq.isEmpty()) {
            long[] curr = pq.poll();
            long cost = curr[0];
            int u = (int) curr[1];
            
            if (cost > dist[u]) continue;
            if (u == n - 1) return true;
            
            for (int[] edge : graph.get(u)) {
                int v = edge[0], w = edge[1];
                if (w < threshold) continue;
                if (v != n - 1 && !online[v]) continue;
                long newCost = cost + w;
                if (newCost > k) continue;
                if (newCost < dist[v]) {
                    dist[v] = newCost;
                    pq.offer(new long[]{newCost, v});
                }
            }
        }
        return false;
    }
}