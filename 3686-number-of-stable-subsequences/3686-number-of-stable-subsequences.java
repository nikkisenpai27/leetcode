class Solution {
    private static final int MOD = 1_000_000_007;

    public int countStableSubsequences(int[] nums) {
        long[] one = new long[2]; // one[p]: valid subseqs ending with 1 element of parity p
        long[] two = new long[2]; // two[p]: valid subseqs ending with 2 consecutive elements of parity p
        long ans = 0;

        for (int num : nums) {
            int p = num & 1;
            int q = p ^ 1;

            long newRun1 = (1L + one[q] + two[q]) % MOD;
            long newRun2 = one[p] % MOD;

            one[p] = (one[p] + newRun1) % MOD;
            two[p] = (two[p] + newRun2) % MOD;
            ans = (ans + newRun1 + newRun2) % MOD;
        }

        return (int) ans;
    }
}