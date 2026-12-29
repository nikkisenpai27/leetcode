class Solution {
    public long maxAlternatingSum(int[] nums) {
        final long NEG_INF = Long.MIN_VALUE / 4;

        long even0 = NEG_INF; // ends at even index (+), 0 deletions
        long odd0 = NEG_INF;  // ends at odd index (-), 0 deletions
        long even1 = NEG_INF; // ends at even index (+), 1 deletion
        long odd1 = NEG_INF;  // ends at odd index (-), 1 deletion
        long ans = NEG_INF;

        for (int val : nums) {
            long x = val;

            // Start a fresh subarray at x (even index, 0 deletions)
            long nEven0 = Math.max(x, odd0 == NEG_INF ? NEG_INF : odd0 + x);
            long nOdd0 = (even0 == NEG_INF) ? NEG_INF : even0 - x;

            long nEven1 = NEG_INF;
            // Extend an existing 1-deletion subarray ending at odd index with +x
            if (odd1 != NEG_INF) nEven1 = Math.max(nEven1, odd1 + x);
            // Or delete x after an even0 subarray (shifts next into even slot)
            if (even0 != NEG_INF) nEven1 = Math.max(nEven1, even0);

            long nOdd1 = NEG_INF;
            // Extend an existing 1-deletion subarray ending at even index with -x
            if (even1 != NEG_INF) nOdd1 = Math.max(nOdd1, even1 - x);
            // Or delete x after an odd0 subarray (shifts next into odd slot)
            if (odd0 != NEG_INF) nOdd1 = Math.max(nOdd1, odd0);

            even0 = nEven0;
            odd0 = nOdd0;
            even1 = nEven1;
            odd1 = nOdd1;

            ans = Math.max(ans, Math.max(Math.max(even0, odd0), Math.max(even1, odd1)));
        }

        return ans;
    }
}