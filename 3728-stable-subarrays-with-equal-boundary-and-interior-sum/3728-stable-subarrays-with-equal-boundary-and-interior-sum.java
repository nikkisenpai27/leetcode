class Solution {
    public long countStableSubarrays(int[] capacity) {
        int n = capacity.length;
        long[] prefix = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            prefix[i] = prefix[i - 1] + capacity[i - 1];
        }

        Map<Long, Map<Long, Integer>> map = new HashMap<>();
        long ans = 0;

        for (int r = 2; r < n; r++) {
            int l = r - 2;
            long keyL = capacity[l];
            long sumL = capacity[l] + prefix[l + 1];

            map.computeIfAbsent(keyL, k -> new HashMap<>())
               .merge(sumL, 1, Integer::sum);

            long keyR = capacity[r];
            long sumR = prefix[r];

            Map<Long, Integer> inner = map.get(keyR);
            if (inner != null) {
                ans += inner.getOrDefault(sumR, 0);
            }
        }

        return ans;
    }
}