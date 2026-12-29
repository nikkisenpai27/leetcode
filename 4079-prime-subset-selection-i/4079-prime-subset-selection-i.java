class Solution {
    private static final int MX = 1_000_000;
    private static final List<Integer> PRIMES = new ArrayList<>();

    static {
        boolean[] isPrime = new boolean[MX + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        
        for (int i = 2; i <= MX; i++) {
            if (isPrime[i]) {
                PRIMES.add(i);
                if (i <= MX / i) {
                    for (int j = i * i; j <= MX; j += i) {
                        isPrime[j] = false;
                    }
                }
            }
        }
    }

    public List<Integer> maxPrimes(int n, int s) {
        List<Integer> ans = new ArrayList<>();
        for (int p : PRIMES) {
            if (p > n || p > s) {
                break;
            }
            ans.add(p);
            s -= p;
        }
        return ans;
    }
}