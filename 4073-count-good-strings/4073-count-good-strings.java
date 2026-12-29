class Solution {
    private static final int MOD = 1_000_000_007;

    public int countGoodStrings(long n) {
        if (n == 1 || n == 2) return 2;
        // Compute Fib(n) where Fib(1)=1, Fib(2)=1
        // Then answer = 2 * Fib(n) % MOD
        long fib = matrixPow(n);
        return (int) ((2 * fib) % MOD);
    }

    // Returns Fib(n) mod MOD
    private long matrixPow(long n) {
        // Transition matrix: [[1,1],[1,0]]
        // [[Fib(k+1), Fib(k)], [Fib(k), Fib(k-1)]]
        long[][] base = {{1, 1}, {1, 0}};
        long[][] res = {{1, 0}, {0, 1}}; // identity

        n--; // we need the matrix raised to (n-1) to get Fib(n)
        while (n > 0) {
            if ((n & 1) == 1) {
                res = mul(res, base);
            }
            base = mul(base, base);
            n >>= 1;
        }
        // res = [[Fib(n), Fib(n-1)], [Fib(n-1), Fib(n-2)]]
        return res[0][0];
    }

    private long[][] mul(long[][] A, long[][] B) {
        long[][] C = new long[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < 2; k++) {
                    C[i][j] = (C[i][j] + A[i][k] * B[k][j]) % MOD;
                }
            }
        }
        return C;
    }
}