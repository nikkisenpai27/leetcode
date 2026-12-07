class Solution {
    private static final int MAX_DEPTH = 6; // k ranges 0..5
    private static final int[] DEPTH_TABLE = new int[65];

    // Precompute popcount-depth for small bit counts (0..64)
    static {
        DEPTH_TABLE[1] = 0;
        for (int i = 2; i <= 64; i++) {
            DEPTH_TABLE[i] = 1 + DEPTH_TABLE[Integer.bitCount(i)];
        }
    }

    private int computeDepth(long x) {
        if (x == 1) return 0;
        return 1 + DEPTH_TABLE[Long.bitCount(x)];
    }

    public int[] popcountDepth(long[] nums, long[][] queries) {
        int n = nums.length;
        FenwickTree[] trees = new FenwickTree[MAX_DEPTH];
        for (int d = 0; d < MAX_DEPTH; d++) {
            trees[d] = new FenwickTree(n);
        }

        // Build: insert each index into the tree for its depth
        for (int i = 0; i < n; i++) {
            int d = computeDepth(nums[i]);
            trees[d].add(i, 1);
        }

        List<Integer> ansList = new ArrayList<>();

        for (long[] q : queries) {
            int type = (int) q[0];
            if (type == 1) {
                int l = (int) q[1], r = (int) q[2], k = (int) q[3];
                if (k >= MAX_DEPTH) {
                    ansList.add(0);
                } else {
                    ansList.add(trees[k].rangeSum(l, r));
                }
            } else {
                int idx = (int) q[1];
                long newVal = q[2];
                int oldDepth = computeDepth(nums[idx]);
                int newDepth = computeDepth(newVal);
                if (oldDepth != newDepth) {
                    trees[oldDepth].add(idx, -1); // Remove from old
                    trees[newDepth].add(idx, 1);  // Add to new
                }
                nums[idx] = newVal;
            }
        }

        int[] ans = new int[ansList.size()];
        for (int i = 0; i < ansList.size(); i++) ans[i] = ansList.get(i);
        return ans;
    }

    // Simple Fenwick Tree (1-indexed internally)
    static class FenwickTree {
        private int[] tree;
        private int n;

        FenwickTree(int n) {
            this.n = n;
            this.tree = new int[n + 1];
        }

        void add(int idx, int delta) {
            idx++; // Convert to 1-indexed
            while (idx <= n) {
                tree[idx] += delta;
                idx += idx & -idx;
            }
        }

        int prefixSum(int idx) {
            idx++;
            int sum = 0;
            while (idx > 0) {
                sum += tree[idx];
                idx -= idx & -idx;
            }
            return sum;
        }

        int rangeSum(int l, int r) {
            return prefixSum(r) - (l > 0 ? prefixSum(l - 1) : 0);
        }
    }
}