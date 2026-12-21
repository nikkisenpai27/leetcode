import java.util.Arrays;

class Solution {
    private static class Fenwick {
        private final int n;
        private final int[] cnt;
        private final long[] sum;
        private final int maxPow;

        Fenwick(int n) {
            this.n = n;
            this.cnt = new int[n + 1];
            this.sum = new long[n + 1];
            int p = 1;
            while ((p << 1) <= n) {
                p <<= 1;
            }
            this.maxPow = p;
        }

        // 1-based index idx
        void add(int idx, int dCnt, long dSum) {
            for (int i = idx; i <= n; i += i & -i) {
                cnt[i] += dCnt;
                sum[i] += dSum;
            }
        }

        // Returns 1-based index of k-th smallest element (1 <= k <= totalCount)
        int kth(int k) {
            int idx = 0;
            int rem = k;
            for (int step = maxPow; step > 0; step >>= 1) {
                int next = idx + step;
                if (next <= n && cnt[next] < rem) {
                    idx = next;
                    rem -= cnt[next];
                }
            }
            return idx + 1;
        }

        // Sum of the smallest t elements
        long sumSmallest(int t, int[] values) {
            if (t <= 0) return 0L;
            int idx = 0;
            int rem = t;
            long res = 0L;
            for (int step = maxPow; step > 0; step >>= 1) {
                int next = idx + step;
                if (next <= n && cnt[next] < rem) {
                    idx = next;
                    rem -= cnt[next];
                    res += sum[next];
                }
            }
            if (rem > 0 && idx + 1 <= n) {
                res += (long) rem * values[idx]; // values is 0-based for idx+1
            }
            return res;
        }

        // Sum of the largest t elements
        long sumLargest(int t, int[] values) {
            if (t <= 0) return 0L;
            int totalCnt = totalCount();
            return totalSum() - sumSmallest(totalCnt - t, values);
        }

        private int totalCount() {
            int res = 0;
            for (int i = n; i > 0; i -= i & -i) {
                res += cnt[i];
            }
            return res;
        }

        private long totalSum() {
            long res = 0L;
            for (int i = n; i > 0; i -= i & -i) {
                res += sum[i];
            }
            return res;
        }
    }

    public long maxSum(int[] nums, int k) {
        int n = nums.length;

        // Coordinate compression
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[m++] = sorted[i];
            }
        }
        int[] values = Arrays.copyOf(sorted, m);

        int[] comp = new int[n];
        for (int i = 0; i < n; i++) {
            comp[i] = Arrays.binarySearch(values, nums[i]) + 1; // 1-based
        }

        long ans = Long.MIN_VALUE;

        for (int l = 0; l < n; l++) {
            Fenwick inside = new Fenwick(m);
            Fenwick outside = new Fenwick(m);

            for (int i = 0; i < n; i++) {
                outside.add(comp[i], 1, nums[i]);
            }

            long window = 0L;
            for (int r = l; r < n; r++) {
                outside.add(comp[r], -1, -nums[r]);
                inside.add(comp[r], 1, nums[r]);
                window += nums[r];

                int inCnt = r - l + 1;
                int outCnt = n - inCnt;
                int limit = Math.min(k, Math.min(inCnt, outCnt));

                if (limit == 0) {
                    ans = Math.max(ans, window);
                    continue;
                }

                int lo = 1;
                int hi = limit;
                int best = 0;

                while (lo <= hi) {
                    int mid = lo + (hi - lo) / 2;
                    int smallIdx = inside.kth(mid);
                    int largeIdx = outside.kth(outCnt - mid + 1);
                    if (values[smallIdx - 1] < values[largeIdx - 1]) {
                        best = mid;
                        lo = mid + 1;
                    } else {
                        hi = mid - 1;
                    }
                }

                if (best == 0) {
                    ans = Math.max(ans, window);
                } else {
                    long cand = window
                            + outside.sumLargest(best, values)
                            - inside.sumSmallest(best, values);
                    ans = Math.max(ans, cand);
                }
            }
        }

        return ans;
    }
}