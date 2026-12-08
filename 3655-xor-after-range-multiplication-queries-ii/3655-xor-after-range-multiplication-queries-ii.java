import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    private static final int MOD = 1_000_000_007;

    public int xorAfterQueries(int[] nums, int[][] queries) {
        int n = nums.length;
        int blockSize = Math.max(1, (int) Math.sqrt(n));

        @SuppressWarnings("unchecked")
        List<int[]>[] smallStepQueries = new ArrayList[blockSize];
        for (int k = 1; k < blockSize; k++) {
            smallStepQueries[k] = new ArrayList<>();
        }

        for (int[] q : queries) {
            int l = q[0];
            int r = q[1];
            int k = q[2];
            int v = q[3];

            if (k >= blockSize) {
                for (int idx = l; idx <= r; idx += k) {
                    nums[idx] = (int) (((long) nums[idx] * v) % MOD);
                }
            } else {
                smallStepQueries[k].add(q);
            }
        }

        long[] diff = new long[n];
        for (int k = 1; k < blockSize; k++) {
            List<int[]> group = smallStepQueries[k];
            if (group.isEmpty()) {
                continue;
            }

            Arrays.fill(diff, 1L);

            for (int[] q : group) {
                int l = q[0];
                int r = q[1];
                long v = q[3];

                diff[l] = (diff[l] * v) % MOD;

                int steps = (r - l) / k;
                long stopLong = (long) l + (long) (steps + 1) * k;
                if (stopLong < n) {
                    int stop = (int) stopLong;
                    long invV = modPow(v, MOD - 2);
                    diff[stop] = (diff[stop] * invV) % MOD;
                }
            }

            for (int i = k; i < n; i++) {
                diff[i] = (diff[i] * diff[i - k]) % MOD;
            }

            for (int i = 0; i < n; i++) {
                if (diff[i] != 1L) {
                    nums[i] = (int) (((long) nums[i] * diff[i]) % MOD);
                }
            }
        }

        int xorSum = 0;
        for (int num : nums) {
            xorSum ^= num;
        }
        return xorSum;
    }

    private long modPow(long base, long exp) {
        long result = 1L;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                result = (result * base) % MOD;
            }
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return result;
    }
}