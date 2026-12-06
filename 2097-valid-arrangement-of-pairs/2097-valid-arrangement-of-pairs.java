class Solution {
    private final Map<Integer, Deque<Integer>> adj = new HashMap<>();
    private final List<int[]> reversedEdges = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> netOutDegree = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            netOutDegree.put(u, netOutDegree.getOrDefault(u, 0) + 1);
            netOutDegree.put(v, netOutDegree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : netOutDegree.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        dfs(start);

        int n = reversedEdges.size();
        int[][] result = new int[n][2];
        for (int i = 0; i < n; i++) {
            result[i] = reversedEdges.get(n - 1 - i);
        }
        return result;
    }

    private void dfs(int u) {
        Deque<Integer> neighbors = adj.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.removeFirst();
            dfs(v);
            reversedEdges.add(new int[]{u, v});
        }
    }
}