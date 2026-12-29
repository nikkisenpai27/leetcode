class Solution {
    public List<Integer> maxPrimeSubset(int n, int s) {
        // 1. Sieve of Eratosthenes
        boolean[] isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        List<Integer> primes = new ArrayList<>();
        
        for (int i = 2; i <= n; i++) {
            if (isPrime[i]) {
                primes.add(i);
                if (i <= n / i) {
                    for (int j = i * i; j <= n; j += i) {
                        isPrime[j] = false;
                    }
                }
            }
        }
        
        // 2. 0/1 Knapsack
        int cap = Math.min(s, primes.stream().mapToInt(Integer::intValue).sum());
        int[] dp = new int[cap + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        
        List<List<Integer>> best = new ArrayList<>();
        for (int i = 0; i <= cap; i++) {
            best.add(new ArrayList<>());
        }
        
        // Process primes from largest to smallest to handle lexicographic order
        for (int idx = primes.size() - 1; idx >= 0; idx--) {
            int p = primes.get(idx);
            for (int j = cap; j >= p; j--) {
                if (dp[j - p] != Integer.MAX_VALUE && dp[j - p] + 1 <= dp[j]) {
                    dp[j] = dp[j - p] + 1;
                    List<Integer> newList = new ArrayList<>();
                    newList.add(p);
                    newList.addAll(best.get(j - p));
                    best.set(j, newList);
                }
            }
        }
        
        // 3. Find the largest reachable sum
        for (int j = cap; j >= 1; j--) {
            if (dp[j] != Integer.MAX_VALUE) {
                List<Integer> ans = new ArrayList<>(best.get(j));
                Collections.sort(ans);  // Output in increasing order
                return ans;
            }
        }
        
        return new ArrayList<>();
    }
}