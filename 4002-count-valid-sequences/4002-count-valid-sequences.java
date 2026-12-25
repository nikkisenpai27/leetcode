class Solution {
    static final int MOD = 1_000_000_007;

    public int countValidSequences(int n, int k) {
        long total = comb(n - 1, k - 1);

        long oddOnly = 0;
        if (((n - k) & 1) == 0) {
            oddOnly = comb((n + k) / 2 - 1, k - 1);
        }

        long ans = (total - oddOnly + MOD) % MOD;
        return (int) ans;
    }

    // Precompute factorials up to max n
    private long[] fact, invFact;

    private long comb(int a, int b) {
        if (b < 0 || b > a || a < 0) return 0;
        ensure(a);
        return fact[a] * invFact[b] % MOD * invFact[a - b] % MOD;
    }

    private void ensure(int a) {
        if (fact != null && fact.length > a) return;
        int N = Math.max(a, 1) + 1;
        fact = new long[N];
        invFact = new long[N];
        fact[0] = 1;
        for (int i = 1; i < N; i++) fact[i] = fact[i - 1] * i % MOD;
        invFact[N - 1] = modPow(fact[N - 1], MOD - 2);
        for (int i = N - 2; i >= 0; i--) invFact[i] = invFact[i + 1] * (i + 1) % MOD;
    }

    private long modPow(long base, long exp) {
        long res = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) res = res * base % MOD;
            base = base * base % MOD;
            exp >>= 1;
        }
        return res;
    }
}