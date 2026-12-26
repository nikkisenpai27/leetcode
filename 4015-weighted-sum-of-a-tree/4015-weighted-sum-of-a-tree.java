class Solution {
    public long weightedSum(int[] parent, int[] nums) {
        int n = nums.length;
        List<List<Integer>> children = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            children.get(parent[i]).add(i);
        }

        int[] depth = new int[n];
        depth[0] = 1;
        int height = 1;

        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(0);

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v : children.get(u)) {
                depth[v] = depth[u] + 1;
                if (depth[v] > height) {
                    height = depth[v];
                }
                queue.offer(v);
            }
        }

        long ans = 0;
        for (int i = 0; i < n; i++) {
            ans += (long) nums[i] * (height - depth[i] + 1);
        }
        return ans;
    }
}