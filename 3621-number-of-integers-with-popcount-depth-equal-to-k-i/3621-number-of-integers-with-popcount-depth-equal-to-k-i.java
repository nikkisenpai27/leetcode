class Solution {
    private static final int MAX_BITS = 64;
    private long[][] nCr = new long[MAX_BITS][MAX_BITS];
    private int[] depth = new int[MAX_BITS];

    public long popcountDepth(long n, int k) {
        // Precompute nCr and depth for small numbers
        for (int i = 0; i < MAX_BITS; i++) {
            nCr[i][0] = nCr[i][i] = 1;
            for (int j = 1; j < i; j++) {
                nCr[i][j] = nCr[i - 1][j - 1] + nCr[i - 1][j];
            }
        }
        depth[1] = 0;
        for (int i = 2; i < MAX_BITS; i++) {
            depth[i] = 1 + depth[Integer.bitCount(i)];
        }

        if (k == 0) return n >= 1 ? 1 : 0; // Only the number 1 has depth 0

        long ans = 0;
        // Find set-bit counts 'c' such that depth[c] == k - 1
        for (int c = 1; c < MAX_BITS; c++) {
            if (depth[c] == k - 1) {
                ans += countNumbersWithSetBits(n, c);
            }
        }
        // Special case: the number 1 itself is counted incorrectly for k=1
        if (k == 1) ans--;
        return ans;
    }

    // Count numbers in [1, n] with exactly 'targetBits' set bits
    private long countNumbersWithSetBits(long n, int targetBits) {
        long count = 0;
        int used = 0;
        int len = 64 - Long.numberOfLeadingZeros(n); // bit length of n

        for (int pos = len - 1; pos >= 0; pos--) {
            if (((n >> pos) & 1) == 1) {
                // If we place 0 here, we can place remaining bits freely
                if (targetBits - used >= 0 && targetBits - used <= pos) {
                    count += nCr[pos][targetBits - used];
                }
                used++; // We place 1 here (following n's bit)
            }
        }
        // Include n itself if it has exactly the target number of set bits
        if (used == targetBits) count++;
        return count;
    }
}