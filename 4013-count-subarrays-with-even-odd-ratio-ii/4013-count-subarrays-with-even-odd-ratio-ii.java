import java.util.Arrays;

class Solution {
    private static class FenwickTree {
        private final int[] tree;

        FenwickTree(int n) {
            this.tree = new int[n + 1];
        }

        void add(int idx, int delta) {
            for (int i = idx; i < tree.length; i += i & -i) {
                tree[i] += delta;
            }
        }

        int query(int idx) {
            int sum = 0;
            for (int i = idx; i > 0; i -= i & -i) {
                sum += tree[i];
            }
            return sum;
        }
    }

    public long countRatioSubarrays(int[] nums, int a, int b) {
        int n = nums.length;
        long[] pref = new long[n + 1];

        for (int i = 0; i < n; i++) {
            long delta = (nums[i] & 1) == 1 ? a : -((long) b);
            pref[i + 1] = pref[i] + delta;
        }

        long[] sorted = pref.clone();
        Arrays.sort(sorted);
        int m = 0;
        for (long val : sorted) {
            if (m == 0 || sorted[m - 1] != val) {
                sorted[m++] = val;
            }
        }

        FenwickTree bit = new FenwickTree(m);
        long ans = 0;

        for (long val : pref) {
            int rank = Arrays.binarySearch(sorted, 0, m, val) + 1;
            ans += bit.query(rank);
            bit.add(rank, 1);
        }

        return ans;
    }
}