class Solution {
    public long countNoZeroPairs(long n) {
        char[] cs = Long.toString(n).toCharArray();
        int m = cs.length;
        int[] digits = new int[m + 1];
        for (int i = 0; i < m; i++) {
            digits[i] = cs[m - 1 - i] - '0';
        }
        digits[m] = 0;

        long[][][] dp = new long[2][2][2];
        dp[0][1][1] = 1;

        for (int pos = 0; pos <= m; pos++) {
            long[][][] ndp = new long[2][2][2];
            int target = digits[pos];

            for (int carry = 0; carry <= 1; carry++) {
                for (int aliveA = 0; aliveA <= 1; aliveA++) {
                    for (int aliveB = 0; aliveB <= 1; aliveB++) {
                        long ways = dp[carry][aliveA][aliveB];
                        if (ways == 0) {
                            continue;
                        }

                        int aStart = aliveA == 1 ? 1 : 0;
                        int aEnd = aliveA == 1 ? 9 : 0;
                        int bStart = aliveB == 1 ? 1 : 0;
                        int bEnd = aliveB == 1 ? 9 : 0;

                        for (int da = aStart; da <= aEnd; da++) {
                            int nextAMax = aliveA == 1 ? 1 : 0;
                            for (int nextA = 0; nextA <= nextAMax; nextA++) {
                                for (int db = bStart; db <= bEnd; db++) {
                                    int sum = da + db + carry;
                                    if (sum % 10 != target) {
                                        continue;
                                    }
                                    int nextCarry = sum / 10;
                                    int nextBMax = aliveB == 1 ? 1 : 0;
                                    for (int nextB = 0; nextB <= nextBMax; nextB++) {
                                        ndp[nextCarry][nextA][nextB] += ways;
                                    }
                                }
                            }
                        }
                    }
                }
            }

            dp = ndp;
        }

        return dp[0][0][0];
    }
}