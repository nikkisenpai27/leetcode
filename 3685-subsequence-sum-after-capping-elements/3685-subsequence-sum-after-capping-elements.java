class Solution {
    public boolean[] subsequenceSumAfterCapping(int[] nums, int k) {
        int n = nums.length;
        boolean[] answer = new boolean[n];
        
        // freq[v] = count of elements with value exactly v
        int[] freq = new int[n + 2];
        for (int v : nums) {
            if (v <= n) {
                freq[v]++;
            }
        }
        
        // cntGe[x] = count of elements with value >= x
        int[] cntGe = new int[n + 2];
        cntGe[n] = freq[n];
        for (int x = n - 1; x >= 1; x--) {
            cntGe[x] = cntGe[x + 1] + freq[x];
        }
        
        // dp[s] = true if sum s is achievable using elements <= current x
        boolean[] dp = new boolean[k + 1];
        dp[0] = true;
        
        for (int x = 1; x <= n; x++) {
            // 1. Check if current x works
            // We can take m elements (capped to x) from the cntGe[x] elements
            int cnt = cntGe[x];
            int maxM = Math.min(cnt, k / x);
            for (int m = 0; m <= maxM; m++) {
                int rem = k - m * x;
                if (dp[rem]) {
                    answer[x - 1] = true;
                    break;
                }
            }
            
            // 2. Add elements with value == x into DP for future caps
            int c = freq[x];
            if (c == 0) continue;
            
            // Binary grouping optimization for multiple identical items
            int power = 1;
            while (c > 0) {
                int take = Math.min(power, c);
                int weight = take * x;
                for (int s = k; s >= weight; s--) {
                    if (!dp[s] && dp[s - weight]) {
                        dp[s] = true;
                    }
                }
                c -= take;
                power <<= 1;
            }
        }
        return answer;
    }
}