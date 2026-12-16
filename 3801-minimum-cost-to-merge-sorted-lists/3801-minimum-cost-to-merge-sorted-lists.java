class Solution {
    public long minMergeCost(int[][] lists) {
        int n = lists.length;
        int total = 1 << n;
        
        // Precompute length and median for each subset
        int[] len = new int[total];
        int[] med = new int[total];
        
        // Collect all values for binary search on median
        int minVal = Integer.MAX_VALUE, maxVal = Integer.MIN_VALUE;
        for (int[] list : lists) {
            for (int v : list) {
                minVal = Math.min(minVal, v);
                maxVal = Math.max(maxVal, v);
            }
        }
        
        for (int mask = 1; mask < total; mask++) {
            // Compute total length of subset
            int sum = 0;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    sum += lists[i].length;
                }
            }
            len[mask] = sum;
            
            // Binary search for median
            int need = (sum + 1) / 2; // left median
            int lo = minVal, hi = maxVal;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                int cnt = 0;
                for (int i = 0; i < n; i++) {
                    if ((mask & (1 << i)) != 0) {
                        cnt += upperBound(lists[i], mid);
                    }
                }
                if (cnt >= need) {
                    hi = mid;
                } else {
                    lo = mid + 1;
                }
            }
            med[mask] = lo;
        }
        
        // DP
        long INF = Long.MAX_VALUE / 2;
        long[] dp = new long[total];
        Arrays.fill(dp, INF);
        dp[0] = 0;
        
        for (int mask = 1; mask < total; mask++) {
            if (Integer.bitCount(mask) == 1) {
                dp[mask] = 0; // Single list requires no merge
                continue;
            }
            // Enumerate all non-empty proper subsets
            for (int sub = (mask - 1) & mask; sub > 0; sub = (sub - 1) & mask) {
                int other = mask ^ sub;
                if (other == 0) continue;
                long cost = dp[sub] + dp[other] + len[sub] + len[other] 
                          + Math.abs(med[sub] - med[other]);
                dp[mask] = Math.min(dp[mask], cost);
            }
        }
        
        return dp[total - 1];
    }
    
    // Count elements <= target in sorted array
    private int upperBound(int[] arr, int target) {
        int lo = 0, hi = arr.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] <= target) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}