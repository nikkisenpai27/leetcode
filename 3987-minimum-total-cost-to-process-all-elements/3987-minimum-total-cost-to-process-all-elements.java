class Solution {
    private static final long MOD = 1_000_000_007L;

    public int minimumCost(int[] nums, int k) {
        long resources = k;
        long totalOps = 0L;
        long ans = 0L;

        for (int num : nums) {
            long x = num;
            if (resources < x) {
                long need = (x - resources + k - 1L) / k;
                resources += need * k;

                long start = totalOps + 1L;
                long end = totalOps + need;
                long count = need;
                long sum = (count % 2L == 0L)
                        ? ((count / 2L) % MOD) * ((start + end) % MOD) % MOD
                        : (count % MOD) * (((start + end) / 2L) % MOD) % MOD;

                ans = (ans + sum) % MOD;
                totalOps = end;
            }
            resources -= x;
        }

        return (int) ans;
    }
}