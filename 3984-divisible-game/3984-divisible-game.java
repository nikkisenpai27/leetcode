import java.util.TreeSet;

class Solution {
    private static final long MOD = 1_000_000_007L;

    public int divisibleGame(int[] nums) {
        TreeSet<Integer> candidates = new TreeSet<>();
        candidates.add(2);

        for (int x : nums) {
            for (int d = 1; (long) d * d <= x; d++) {
                if (x % d == 0) {
                    if (d > 1) candidates.add(d);
                    int other = x / d;
                    if (other > 1) candidates.add(other);
                }
            }
        }

        long bestDiff = Long.MIN_VALUE;
        int bestK = 2;

        for (int k : candidates) {
            long cur = 0L;
            long maxSub = Long.MIN_VALUE;
            for (int x : nums) {
                long w = (x % k == 0) ? x : - (long) x;
                cur = Math.max(w, cur + w);
                if (cur > maxSub) {
                    maxSub = cur;
                }
            }
            if (maxSub > bestDiff) {
                bestDiff = maxSub;
                bestK = k;
            }
        }

        long ans = ((bestDiff % MOD) * bestK) % MOD;
        if (ans < 0) ans += MOD;
        return (int) ans;
    }
}