import java.util.*;

class Solution {
    private static class Edge {
        int to;
        long cost;
        long taxCost;

        Edge(int to, long cost, long taxCost) {
            this.to = to;
            this.cost = cost;
            this.taxCost = taxCost;
        }
    }

    public int[] minCost(int n, int[] prices, int[][] roads) {
        List<List<Edge>> graph = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] road : roads) {
            int u = road[0];
            int v = road[1];
            long cost = road[2];
            long tax = road[3];
            long taxCost = cost * tax;

            graph.get(u).add(new Edge(v, cost, taxCost));
            graph.get(v).add(new Edge(u, cost, taxCost));
        }

        int[] ans = new int[n];
        final long INF = Long.MAX_VALUE / 4;

        for (int i = 0; i < n; i++) {
            long[] go = dijkstra(n, graph, i, false, INF);
            long[] back = dijkstra(n, graph, i, true, INF);

            long best = prices[i];
            for (int j = 0; j < n; j++) {
                if (go[j] < INF && back[j] < INF) {
                    long total = go[j] + prices[j] + back[j];
                    if (total < best) {
                        best = total;
                    }
                }
            }
            ans[i] = (int) best;
        }

        return ans;
    }

    private long[] dijkstra(int n, List<List<Edge>> graph, int src, boolean useTax, long inf) {
        long[] dist = new long[n];
        Arrays.fill(dist, inf);
        dist[src] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        pq.offer(new long[]{0L, src});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            long d = cur[0];
            int u = (int) cur[1];

            if (d > dist[u]) {
                continue;
            }

            for (Edge e : graph.get(u)) {
                long w = useTax ? e.taxCost : e.cost;
                if (dist[u] + w < dist[e.to]) {
                    dist[e.to] = dist[u] + w;
                    pq.offer(new long[]{dist[e.to], e.to});
                }
            }
        }

        return dist;
    }
}   