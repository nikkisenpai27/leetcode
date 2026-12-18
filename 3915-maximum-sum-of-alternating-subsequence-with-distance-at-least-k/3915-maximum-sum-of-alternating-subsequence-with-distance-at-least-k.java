class Solution {
    private static class FenwickMax {
        private final long[] tree;

        FenwickMax(int n) {
            tree = new long[n + 1];
        }

        void update(int idx, long val) {
            for (int i = idx; i < tree.length; i += i & -i) {
                if (val > tree[i]) {
                    tree[i] = val;
                }
            }
        }

        long query(int idx) {
            long res = 0;
            for (int i = idx; i > 0; i -= i & -i) {
                if (tree[i] > res) {
                    res = tree[i];
                }
            }
            return res;
        }
    }

    public long maxAlternatingSum(int[] nums, int k) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int m = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[m++] = sorted[i];
            }
        }

        FenwickMax bit0 = new FenwickMax(m); // max dp[j][0] for nums[j] < nums[i]
        FenwickMax bit1 = new FenwickMax(m); // max dp[j][1] for nums[j] > nums[i]

        long[][] dp = new long[n][2];
        long ans = 0;

        for (int i = 0; i < n; i++) {
            if (i >= k) {
                int prevRank = rank(sorted, m, nums[i - k]);
                bit0.update(prevRank, dp[i - k][0]);
                bit1.update(m + 1 - prevRank, dp[i - k][1]);
            }

            int r = rank(sorted, m, nums[i]);
            long bestFromPeak = bit1.query(m - r);
            long bestFromValley = bit0.query(r - 1);

            dp[i][0] = nums[i] + bestFromPeak;
            dp[i][1] = nums[i] + bestFromValley;

            ans = Math.max(ans, Math.max(dp[i][0], dp[i][1]));
        }

        return ans;
    }

    private int rank(int[] sorted, int m, int x) {
        int lo = 0, hi = m;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (sorted[mid] >= x) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo + 1; // 1-indexed
    }
}