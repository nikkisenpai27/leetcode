class Solution {
    public int kthDigit(long k) {
        // Block 0 (1..9) contributes 9 single-digit numbers in increasing order.
        if (k <= 9) {
            return (int) k;
        }
        k -= 9;

        int d = 2;          // number of digits per number in the current group
        long start = 1;     // first block index b for digit length d (10^(d-2))
        long pow10 = 1;     // 10^(d-2)

        while (true) {
            long blockCount = 9L * pow10;     // blocks b in [10^(d-2), 10^(d-1) - 1]
            long blockDigits = 10L * d;       // 10 numbers * d digits each
            long groupDigits = blockCount * blockDigits;

            if (k <= groupDigits) {
                break;
            }
            k -= groupDigits;
            d++;
            pow10 *= 10L;
            start = pow10;
        }

        long blockDigits = 10L * d;
        long b = start + (k - 1) / blockDigits;
        long offsetInBlock = (k - 1) % blockDigits;
        long idxInBlock = offsetInBlock / d;     // 0..9
        int digitIdx = (int) (offsetInBlock % d);

        long num = (b % 2 == 0) ? (10L * b + idxInBlock) : (10L * b + 9L - idxInBlock);
        return Long.toString(num).charAt(digitIdx) - '0';
    }
}